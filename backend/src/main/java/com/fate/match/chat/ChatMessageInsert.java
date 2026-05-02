package com.fate.match.chat;

public class ChatMessageInsert {
    private Long id;
    private final Long senderId;
    private final Long receiverId;
    private final String content;

    public ChatMessageInsert(Long senderId, Long receiverId, String content) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.content = content;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSenderId() {
        return senderId;
    }

    public Long getReceiverId() {
        return receiverId;
    }

    public String getContent() {
        return content;
    }
}
