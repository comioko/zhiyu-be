package github.comioko.auth.dto;

import java.time.Instant;

/**
 * @author comioko
 * @version 1.0
 * @className GeneratedRefreshToken
 * @since 1.0
 */
public record GeneratedRefreshToken(
        String token,
        String jti,
        Instant expiresAt
) {
}
