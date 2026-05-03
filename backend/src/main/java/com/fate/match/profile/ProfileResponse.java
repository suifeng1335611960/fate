package com.fate.match.profile;

import java.time.LocalDateTime;
import java.util.List;

public record ProfileResponse(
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
        LocalDateTime createdAt,
        List<String> photoUrls
) {
    public static ProfileResponse from(Profile profile, List<String> photoUrls) {
        return new ProfileResponse(
                profile.id(),
                profile.userId(),
                profile.nickname(),
                profile.avatarUrl(),
                profile.gender(),
                profile.maritalStatus(),
                profile.birthYear(),
                profile.heightCm(),
                profile.weightKg(),
                profile.education(),
                profile.job(),
                profile.hometown(),
                profile.residence(),
                profile.income(),
                profile.carStatus(),
                profile.houseStatus(),
                profile.marriagePlan(),
                profile.hobbies(),
                profile.partnerRequirement(),
                profile.selfIntro(),
                profile.wechatNo(),
                profile.phone(),
                profile.favorite(),
                profile.createdAt(),
                photoUrls
        );
    }
}
