package github.comioko.auth.mapper;

import github.comioko.auth.domain.RefreshToken;
import org.apache.ibatis.annotations.*;

/**
 * @author comioko
 * @version 1.0
 * @className RefreshTokenMapper
 * @since 1.0
 */
@Mapper
public interface RefreshTokenMapper {
    @Insert("""
            INSERT INTO refresh_tokens (
                id, user_id, token, token_jti, status, expires_at, created_at, updated_at
            ) VALUES (
                #{id}, #{userId}, #{token}, #{tokenJti}, #{status}, #{expiresAt}, #{createdAt}, #{updatedAt}
            )
            """)
    int insert(RefreshToken refreshToken);

    @Select("""
            SELECT * FROM refresh_tokens
            WHERE token_jti = #{tokenJti}
            LIMIT 1
            """)
    RefreshToken findByTokenJti(String tokenJti);

    @Update("""
            UPDATE refresh_tokens
            SET status = #{status}, updated_at = #{updatedAt}
            WHERE id = #{id}
            """)
    int updateStatusById(
            @Param("id") Long id,
            @Param("status") String status,
            @Param("updatedAt") java.time.LocalDateTime updatedAt
    );
    @Update("""
            UPDATE refresh_tokens
            SET status = 'REVOKED', updated_at = #{updatedAt}
            WHERE token_jti = #{tokenJti}
            """)
    int revokeByTokenJti(
            @Param("tokenJti") String tokenJti,
            @Param("updatedAt") java.time.LocalDateTime updatedAt
    );
}
