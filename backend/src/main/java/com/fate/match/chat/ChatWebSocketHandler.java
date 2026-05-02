package com.fate.match.chat;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fate.match.auth.CurrentUser;
import com.fate.match.user.User;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ChatWebSocketHandler extends TextWebSocketHandler {
    private final CurrentUser currentUser;
    private final ChatMapper chats;
    private final ObjectMapper objectMapper;
    private final Map<Long, WebSocketSession> sessions = new ConcurrentHashMap<>();

    public ChatWebSocketHandler(CurrentUser currentUser, ChatMapper chats, ObjectMapper objectMapper) {
        this.currentUser = currentUser;
        this.chats = chats;
        this.objectMapper = objectMapper;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String token = tokenFrom(session.getUri());
        User user = currentUser.requireToken(token);
        session.getAttributes().put("userId", user.id());
        sessions.put(user.id(), session);
        send(session, Map.of("type", "CONNECTED", "userId", user.id()));
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        Long userId = (Long) session.getAttributes().get("userId");
        JsonNode payload = objectMapper.readTree(message.getPayload());
        String type = payload.path("type").asText();
        if ("SEND".equals(type)) {
            Long toUserId = payload.path("toUserId").asLong();
            String content = payload.path("content").asText("").trim();
            if (content.isBlank()) {
                return;
            }
            ChatMessageInsert insert = new ChatMessageInsert(userId, toUserId, content);
            chats.create(insert);
            ChatMessage saved = chats.findById(insert.getId());
            send(session, Map.of("type", "MESSAGE", "message", saved));
            WebSocketSession receiver = sessions.get(toUserId);
            if (receiver != null && receiver.isOpen()) {
                send(receiver, Map.of("type", "MESSAGE", "message", saved));
            }
        }
        if ("READ".equals(type)) {
            Long targetUserId = payload.path("targetUserId").asLong();
            chats.markRead(userId, targetUserId);
            WebSocketSession target = sessions.get(targetUserId);
            if (target != null && target.isOpen()) {
                send(target, Map.of("type", "READ_RECEIPT", "readerUserId", userId));
            }
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        Object userId = session.getAttributes().get("userId");
        if (userId instanceof Long id) {
            sessions.remove(id);
        }
    }

    private String tokenFrom(URI uri) {
        return UriComponentsBuilder.fromUri(uri).build().getQueryParams().getFirst("token");
    }

    private void send(WebSocketSession session, Object payload) throws Exception {
        session.sendMessage(new TextMessage(objectMapper.writeValueAsString(payload)));
    }
}
