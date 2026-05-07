package github.comioko.user.domain;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author comioko
 * @version 1.0
 * @className User
 * @since 1.0
 */
@Data
public class User {
    private Long id;
    private String username;
    private String passwordHash;
    private String nickname;
    private String avatar;
    private String bio;
    private String phone;
    private String email;
    private String gender;
    private LocalDate birthday;
    private String zgId;
    private String school;
    private String tagsJson;
    private String status;
    private String roles;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

