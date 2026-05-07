package github.comioko.user.mapper;

import github.comioko.user.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * @author comioko
 * @version 1.0
 * @className UserMapper
 * @since 1.0
 */
@Mapper
public interface UserMapper {
    @Select("SELECT * FROM users WHERE id = #{id}")
    User findById(Long id);

    @Select("""
            SELECT * FROM users
            WHERE username = #{identifier}
               OR phone = #{identifier}
               OR email = #{identifier}
            LIMIT 1
            """)
    User findByIdentifier(String identifier);
}
