package github.comioko.common;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.Map;

/**
 * @author comioko
 * @version 1.0
 * @className RedisTestController
 * @since 1.0
 */
@RestController
@RequestMapping("/api/test/redis")
@RequiredArgsConstructor
public class RedisTestController {

    private final StringRedisTemplate redisTemplate;

    @PostMapping
    public Map<String,Object> set() {
        redisTemplate.opsForValue().set("test:hello","zhiyu", Duration.ofMinutes(5));
        return Map.of("result","ok");

    }

    @GetMapping
    public Map<String, Object> get() {
        String value = redisTemplate.opsForValue().get("test:hello");
        return Map.of("value", value);
    }
}
