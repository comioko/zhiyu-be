package github.comioko.auth.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * @author comioko
 * @version 1.0
 * @className LoginRequest
 * @since 1.0
 */
public record LoginRequest (
        @NotBlank(message = "identifierType 不能为空")
        String identifierType,

        @NotBlank(message = "identifier 不能为空")
        String identifier,

        String code,

        String password
){
}
