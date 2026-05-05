package com.fate.match.user;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Optional;

@Mapper
public interface UserMapper {
    Optional<User> findByToken(@Param("token") String token);

    Optional<User> findById(@Param("id") Long id);

    Optional<User> findByOpenid(@Param("openid") String openid);

    void upsertWechatBase(@Param("openid") String openid,
                          @Param("nickname") String nickname,
                          @Param("avatarUrl") String avatarUrl,
                          @Param("token") String token);

    void upsertWechatUserinfo(@Param("openid") String openid,
                              @Param("nickname") String nickname,
                              @Param("avatarUrl") String avatarUrl,
                              @Param("token") String token);
}
