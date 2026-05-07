package github.comioko.auth.security;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import github.comioko.auth.config.JwtProperties;
import github.comioko.auth.dto.GeneratedRefreshToken;
import github.comioko.user.domain.User;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/**
 * @author comioko
 * @version 1.0
 * @className JwtTokenService
 * @since 1.0
 */
@Service
public class JwtTokenService {
    private final JwtProperties jwtProperties;
    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;

    public JwtTokenService(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;

        byte[] keyBytes = jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8);
        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "HmacSHA256");

        this.jwtEncoder = new NimbusJwtEncoder(new ImmutableSecret<>(secretKey));
        this.jwtDecoder = NimbusJwtDecoder.withSecretKey(secretKey)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
    }

    public String generateAccessToken(User user) {
        Instant now = Instant.now();
        Duration ttl = Duration.parse("PT" + normalizeDuration(jwtProperties.getAccessTokenTtl()));

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(jwtProperties.getIssuer())
                .issuedAt(now)
                .expiresAt(now.plus(ttl))
                .subject(String.valueOf(user.getId()))
                .claim("username", user.getUsername())
                .claim("nickname", user.getNickname())
                .claim("roles", parseRoles(user.getRoles()))
                .claim("token_type", "access")
                .build();

        JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();
        return jwtEncoder.encode(JwtEncoderParameters.from(jwsHeader, claims)).getTokenValue();
    }

    public GeneratedRefreshToken generateRefreshToken(User user) {
        Instant now = Instant.now();
        Duration ttl = Duration.parse("PT" + normalizeDuration(jwtProperties.getRefreshTokenTtl()));
        String jti = UUID.randomUUID().toString();
        Instant expiresAt = now.plus(ttl);

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(jwtProperties.getIssuer())
                .issuedAt(now)
                .expiresAt(expiresAt)
                .subject(String.valueOf(user.getId()))
                .id(jti)
                .claim("token_type", "refresh")
                .build();

        JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(jwsHeader, claims)).getTokenValue();

        return new GeneratedRefreshToken(token, jti, expiresAt);
    }

    public Jwt decode(String token) {
        return jwtDecoder.decode(token);
    }

    public long getAccessTokenExpiresInSeconds() {
        Duration ttl = Duration.parse("PT" + normalizeDuration(jwtProperties.getAccessTokenTtl()));
        return ttl.getSeconds();
    }

    private List<String> parseRoles(String roles) {
        if (roles == null || roles.isBlank()) {
            return List.of("USER");
        }
        return Arrays.stream(roles.split(","))
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .toList();
    }

    private String normalizeDuration(String raw) {
        String value = raw.trim().toUpperCase();
        if (value.endsWith("M")) {
            return value;
        }
        if (value.endsWith("D")) {
            long days = Long.parseLong(value.substring(0, value.length() - 1));
            return (days * 24) + "H";
        }
        return value;
    }
}
