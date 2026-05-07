package github.comioko.auth.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author comioko
 * @version 1.0
 * @className JwtProperties
 * @since 1.0
 */
@ConfigurationProperties(prefix = "auth.jwt")
@Component
@Data
public class JwtProperties {
    private String issuer;
    private String secret;
    private String accessTokenTtl;
    private String refreshTokenTtl;


}
