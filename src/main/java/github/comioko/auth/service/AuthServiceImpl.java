package github.comioko.auth.service;

import github.comioko.auth.domain.RefreshToken;
import github.comioko.auth.dto.*;
import github.comioko.auth.mapper.RefreshTokenMapper;
import github.comioko.auth.security.JwtTokenService;
import github.comioko.auth.util.IdGenerator;
import github.comioko.common.exception.BizException;
import github.comioko.common.exception.ErrorCode;
import github.comioko.user.domain.User;
import github.comioko.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.List;

/**
 * @author comioko
 * @version 1.0
 * @className AuthServiceImpl
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    private final RefreshTokenMapper refreshTokenMapper;
    private final IdGenerator idGenerator;

    @Override
    @Transactional
    public TokenResponse login(LoginRequest loginRequest) {
        if(loginRequest.password() == null || loginRequest.password().isBlank()) {
            throw new BizException(ErrorCode.BAD_REQUEST,"当前只支持密码登录");
        }
        User user = userMapper.findByIdentifier(loginRequest.identifier());
        if (user==null) {
            throw new BizException(ErrorCode.AUTH_INVALID_CREDENTIALS);
        }
        if(!"1".equals(user.getStatus())){
            throw new BizException(ErrorCode.FORBIDDEN,"用户状态不可用！");
        }
        if (!passwordEncoder.matches(loginRequest.password(), user.getPasswordHash())) {
            throw new BizException(ErrorCode.AUTH_INVALID_CREDENTIALS);
        }

        String accessToken = jwtTokenService.generateAccessToken(user);
        GeneratedRefreshToken generatedRefreshToken = jwtTokenService.generateRefreshToken(user);

        LocalDateTime now = LocalDateTime.now();
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setId(idGenerator.nextId());
        refreshToken.setUserId(user.getId());
        refreshToken.setToken(generatedRefreshToken.token());
        refreshToken.setTokenJti(generatedRefreshToken.jti());
        refreshToken.setStatus("ACTIVE");
        refreshToken.setExpiresAt(LocalDateTime.ofInstant(generatedRefreshToken.expiresAt(), ZoneOffset.UTC));
        refreshToken.setCreatedAt(now);
        refreshToken.setUpdatedAt(now);

        refreshTokenMapper.insert(refreshToken);
        return  new TokenResponse(
                accessToken,
                generatedRefreshToken.token(),
                "Bearer",
                jwtTokenService.getAccessTokenExpiresInSeconds()
        );
    }

    @Override
    @Transactional
    public TokenResponse refresh(RefreshTokenRequest request) {
        Jwt jwt;
        try {
            jwt = jwtTokenService.decode(request.refreshToken());
        } catch (Exception ex) {
            throw new BizException(ErrorCode.UNAUTHORIZED, "refreshToken 无效");
        }

        String tokenType = jwt.getClaimAsString("token_type");
        if (!"refresh".equals(tokenType)) {
            throw new BizException(ErrorCode.UNAUTHORIZED, "token 类型错误");
        }

        String jti = jwt.getId();
        if (jti == null || jti.isBlank()) {
            throw new BizException(ErrorCode.UNAUTHORIZED, "refreshToken 缺少 jti");
        }

        RefreshToken stored = refreshTokenMapper.findByTokenJti(jti);
        if (stored == null) {
            throw new BizException(ErrorCode.UNAUTHORIZED, "refreshToken 不存在");
        }

        if (!"ACTIVE".equalsIgnoreCase(stored.getStatus())) {
            throw new BizException(ErrorCode.UNAUTHORIZED, "refreshToken 已失效");
        }

        if (!stored.getToken().equals(request.refreshToken())) {
            throw new BizException(ErrorCode.UNAUTHORIZED, "refreshToken 不匹配");
        }
        if (stored.getExpiresAt().isBefore(LocalDateTime.now(ZoneOffset.UTC))) {
            refreshTokenMapper.updateStatusById(stored.getId(), "EXPIRED", LocalDateTime.now());
            throw new BizException(ErrorCode.UNAUTHORIZED, "refreshToken 已过期");
        }

        User user = userMapper.findById(Long.valueOf(jwt.getSubject()));
        if (user == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "用户不存在");
        }

        if (!"1".equalsIgnoreCase(user.getStatus())) {
            throw new BizException(ErrorCode.FORBIDDEN, "用户状态不可用");
        }

        refreshTokenMapper.updateStatusById(stored.getId(), "REVOKED", LocalDateTime.now());
        String newAccessToken = jwtTokenService.generateAccessToken(user);
        GeneratedRefreshToken newRefreshToken = jwtTokenService.generateRefreshToken(user);

        LocalDateTime now = LocalDateTime.now();
        RefreshToken newStored = new RefreshToken();
        newStored.setId(idGenerator.nextId());
        newStored.setUserId(user.getId());
        newStored.setToken(newRefreshToken.token());
        newStored.setTokenJti(newRefreshToken.jti());
        newStored.setStatus("ACTIVE");
        newStored.setExpiresAt(LocalDateTime.ofInstant(newRefreshToken.expiresAt(), ZoneOffset.UTC));
        newStored.setCreatedAt(now);
        newStored.setUpdatedAt(now);

        refreshTokenMapper.insert(newStored);

        return new TokenResponse(
                newAccessToken,
                newRefreshToken.token(),
                "Bearer",
                jwtTokenService.getAccessTokenExpiresInSeconds()
        );

    }

    @Override
    public AuthUserResponse me(Long currentUserId) {
        User user = userMapper.findById(currentUserId);
        if (user == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "用户不存在");
        }

        List<String> roles = user.getRoles() == null || user.getRoles().isBlank()
                ? List.of("USER")
                : Arrays.stream(user.getRoles().split(","))
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .toList();

        return new AuthUserResponse(
                user.getId(),
                user.getUsername(),
                user.getNickname(),
                roles,
                user.getCreatedAt()
        );
    }

    @Override
    @Transactional
    public void logout(LogoutRequest request) {
        Jwt jwt;
        try {
            jwt = jwtTokenService.decode(request.refreshToken());
        } catch (Exception ex) {
            return;
        }

        String jti = jwt.getId();
        if (jti == null || jti.isBlank()) {
            return;
        }

        refreshTokenMapper.revokeByTokenJti(jti, LocalDateTime.now());
    }
}
