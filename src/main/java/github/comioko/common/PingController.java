package github.comioko.common;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @author comioko
 * @version 1.0
 * @className Ping
 * @since 1.0
 */
@Controller
@RestController
public class PingController {

    @GetMapping("/api/ping")
    public Map<String,Object> ping(){
        return Map.of(
                "message","pong",
                "status","ok"
        );
    }

}
