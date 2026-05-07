package github.comioko.auth.service;

import github.comioko.auth.dto.*;

/**
 * @author comioko
 * @version 1.0
 * @className AuthService
 * @since 1.0
 */
public interface AuthService {

    TokenResponse login(LoginRequest loginRequest);

    TokenResponse refresh(RefreshTokenRequest request);

    AuthUserResponse me(Long currentUserId);

    void logout(LogoutRequest request);


}
