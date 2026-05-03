package com.fate.match.profile;

import java.util.List;

public record ProfileRequest(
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
        List<String> photoUrls
) {
}
