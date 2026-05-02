package com.fate.match.profile;

import java.time.LocalDateTime;

public record Profile(
        Long id,
        Long userId,
        String nickname,
        String avatarUrl,
        String gender,
        String maritalStatus,
        Integer birthYear,
        Integer heightCm,
        Integer weightKg,
        String education,
        String job,
        String hometown,
        String residence,
        String income,
        String carStatus,
        String houseStatus,
        String marriagePlan,
        String hobbies,
        String partnerRequirement,
        String selfIntro,
        String wechatNo,
        String phone,
        boolean favorite,
        LocalDateTime createdAt
) {
    public int age() {
        return 2026 - birthYear;
    }
}
