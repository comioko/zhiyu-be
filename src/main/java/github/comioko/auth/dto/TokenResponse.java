package github.comioko.auth.dto;

/**
 * @author comioko
 * @version 1.0
 * @className TokenResponse
 * @since 1.0
 */
public record TokenResponse(
        String accessToken,
        String refreshToken,
        String tokenType,
        long expiresIn
) {
}
