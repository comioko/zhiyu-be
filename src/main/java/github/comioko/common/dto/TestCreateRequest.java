package github.comioko.common.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * @author comioko
 * @version 1.0
 * @className TestCreateRequest
 * @since 1.0
 */
public record TestCreateRequest(

        @NotBlank(message = "标题不能为空！")
        @Size(max = 20,message = "标题长度不能超过20！")
        String title,

        @NotBlank(message = "内容不能为空！")
        String content
) {
}
