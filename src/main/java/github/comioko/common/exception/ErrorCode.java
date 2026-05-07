package github.comioko.common.exception;

import org.springframework.http.HttpStatus;

/**
 * @author comioko
 * @version 1.0
 * @className ErrorCode
 * @since 1.0
 */
public enum ErrorCode {
    BAD_REQUEST(HttpStatus.BAD_REQUEST, "BAD_REQUEST", "请求不合法"),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "UNAUTHORIZED", "未认证或令牌无效"),
    FORBIDDEN(HttpStatus.FORBIDDEN, "FORBIDDEN", "无权限访问"),
    NOT_FOUND(HttpStatus.NOT_FOUND, "NOT_FOUND", "资源不存在"),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "METHOD_NOT_ALLOWED", "请求方法不支持"),
    UNSUPPORTED_MEDIA_TYPE(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "UNSUPPORTED_MEDIA_TYPE", "内容类型不支持"),
    VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", "参数校验失败"),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_SERVER_ERROR", "服务器内部错误"),

    AUTH_INVALID_CREDENTIALS(HttpStatus.BAD_REQUEST, "AUTH_INVALID_CREDENTIALS", "用户名或密码错误"),
    AUTH_TOKEN_EXPIRED(HttpStatus.UNAUTHORIZED, "AUTH_TOKEN_EXPIRED", "Token 已过期"),

    VERIFICATION_CODE_NOT_FOUND(HttpStatus.BAD_REQUEST, "VERIFICATION_CODE_NOT_FOUND", "验证码不存在或已过期"),
    VERIFICATION_CODE_MISMATCH(HttpStatus.BAD_REQUEST, "VERIFICATION_CODE_MISMATCH", "验证码不匹配"),
    VERIFICATION_CODE_ATTEMPTS_EXCEEDED(HttpStatus.BAD_REQUEST, "VERIFICATION_CODE_ATTEMPTS_EXCEEDED", "验证码尝试次数超限"),

    ZGID_EXISTS(HttpStatus.BAD_REQUEST, "ZGID_EXISTS", "知光号已存在");

    private final HttpStatus httpStatus;
    private final String code;
    private final String defaultMessage;

    ErrorCode(HttpStatus httpStatus, String code, String defaultMessage) {
        this.httpStatus = httpStatus;
        this.code = code;
        this.defaultMessage = defaultMessage;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public String getCode() {
        return code;
    }

    public String getDefaultMessage() {
        return defaultMessage;
    }
}
