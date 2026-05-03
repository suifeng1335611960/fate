package com.fate.match.chat;

import java.time.LocalDateTime;

public record ChatSummary(
        Long targetUserId,
        String nickname,
        String avatarUrl,
        String lastContent,
        LocalDateTime lastTime,
        int messageCount,
        int unreadCount
) {
}
