package com.fate.match.chat;

import com.fate.match.auth.CurrentUser;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chats")
public class ChatController {
    private final CurrentUser currentUser;
    private final ChatMapper chats;

    public ChatController(CurrentUser currentUser, ChatMapper chats) {
        this.currentUser = currentUser;
        this.chats = chats;
    }

    @GetMapping
    public List<ChatSummary> chats(HttpServletRequest request) {
        var user = currentUser.require(request);
        return chats.chats(user.id());
    }

    @GetMapping("/{targetUserId}/messages")
    public List<ChatMessage> messages(HttpServletRequest request, @PathVariable Long targetUserId) {
        var user = currentUser.require(request);
        chats.markRead(user.id(), targetUserId);
        return chats.messages(user.id(), targetUserId);
    }

    @PostMapping("/{targetUserId}/read")
    public Map<String, String> read(HttpServletRequest request, @PathVariable Long targetUserId) {
        var user = currentUser.require(request);
        chats.markRead(user.id(), targetUserId);
        return Map.of("message", "已读");
    }
}
