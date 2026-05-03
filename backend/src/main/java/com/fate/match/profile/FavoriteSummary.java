package com.fate.match.profile;

import java.time.LocalDateTime;

public record FavoriteSummary(
        Long favoriteId,
        Long profileId,
        Long userId,
        String nickname,
        String avatarUrl,
        String gender,
        Integer birthYear,
        String hometown,
        String residence,
        String job,
        LocalDateTime favoriteTime
) {
}
