package com.fate.match.chat;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ChatMapper {
    void create(ChatMessageInsert message);

    ChatMessage findById(@Param("id") Long id);

    List<ChatMessage> messages(@Param("currentUserId") Long currentUserId, @Param("targetUserId") Long targetUserId);

    List<ChatSummary> chats(@Param("currentUserId") Long currentUserId);

    void markRead(@Param("readerId") Long readerId, @Param("senderId") Long senderId);
}
