package github.comioko.bcrypt;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * @author comioko
 * @version 1.0
 * @className testBcrypt
 * @since 1.0
 */
public class testBcrypt {

    @Test
    public void testBcrypt(){
        System.out.println(new BCryptPasswordEncoder().encode("123456"));
    }
}
