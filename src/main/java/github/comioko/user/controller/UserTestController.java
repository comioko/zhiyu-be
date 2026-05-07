package github.comioko.user.controller;

import github.comioko.user.domain.User;
import github.comioko.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author comioko
 * @version 1.0
 * @className UserTestController
 * @since 1.0
 */
@RestController
@RequestMapping("/api/test/users")
@RequiredArgsConstructor
public class UserTestController {

    private final UserMapper userMapper;
    @GetMapping("/{id}")
    public User findById(@PathVariable Long id) {
        return userMapper.findById(id);
    }
}
