package com.fate.match.user;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Optional;

@Mapper
public interface UserMapper {
    Optional<User> findByToken(@Param("token") String token);

    Optional<User> findById(@Param("id") Long id);

    void upsertMock(@Param("openid") String openid,
                    @Param("nickname") String nickname,
                    @Param("avatarUrl") String avatarUrl,
                    @Param("gender") String gender,
                    @Param("token") String token);

    void upsertWechat(@Param("openid") String openid,
                      @Param("unionid") String unionid,
                      @Param("nickname") String nickname,
                      @Param("avatarUrl") String avatarUrl,
                      @Param("token") String token);
}
