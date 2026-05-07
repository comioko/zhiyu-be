package github.comioko.auth.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * @author comioko
 * @version 1.0
 * @className RefreshTokenRequest
 * @since 1.0
 */
public record RefreshTokenRequest(
        @NotBlank(message = "refreshToken 不能为空")
        String refreshToken
) {
}
