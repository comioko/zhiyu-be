package github.comioko.auth.domain;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author comioko
 * @version 1.0
 * @className RefreshToken
 * @since 1.0
 */
@Data
public class RefreshToken {

    private Long id;
    private Long userId;
    private String token;
    private String tokenJti;
    private String status;
    private LocalDateTime expiresAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
