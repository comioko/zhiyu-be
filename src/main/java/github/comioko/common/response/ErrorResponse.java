package github.comioko.common.response;

import java.time.OffsetDateTime;

/**
 * @author comioko
 * @version 1.0
 * @className ErrorResponse
 * @since 1.0
 */
//定义统一错误响应
public record ErrorResponse (
        String code,
        String message,
        String path,
        OffsetDateTime timestamp
){
}
