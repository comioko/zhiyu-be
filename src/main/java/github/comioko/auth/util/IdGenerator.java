package github.comioko.auth.util;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

/**
 * @author comioko
 * @version 1.0
 * @className IdGenerator
 * @since 1.0
 */
@Component
public class IdGenerator {

    private final AtomicLong atomicLong = new AtomicLong(100000);

    public long nextId() {
        return atomicLong.incrementAndGet();
    }
}
