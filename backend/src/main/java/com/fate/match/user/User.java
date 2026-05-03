package com.fate.match.user;

public record User(
        Long id,
        String openid,
        String unionid,
        String token,
        String nickname,
        String avatarUrl,
        String gender
) {
}
