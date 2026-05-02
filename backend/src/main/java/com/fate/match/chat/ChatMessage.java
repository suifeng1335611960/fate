package com.fate.match.chat;

import java.time.LocalDateTime;

public record ChatMessage(
        Long id,
        Long senderId,
        Long receiverId,
        String senderNickname,
        String senderAvatarUrl,
        String receiverNickname,
        String receiverAvatarUrl,
        String content,
        LocalDateTime createdAt,
        LocalDateTime readAt
) {
    public boolean read() {
        return readAt != null;
    }
}
