package github.comioko.auth.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author comioko
 * @version 1.0
 * @className AuthUserResponse
 * @since 1.0
 */
public record AuthUserResponse(
        Long id,
        String username,
        String nickname,
        List<String> roles,
        LocalDateTime createdAt
) {
}
