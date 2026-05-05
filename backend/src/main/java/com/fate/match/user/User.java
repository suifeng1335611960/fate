package com.fate.match.user;

public record User(
        Long id,
        String openid,
        String token,
        String nickname,
        String avatarUrl,
        String gender,
        Boolean wechatProfileReady
) {
}
