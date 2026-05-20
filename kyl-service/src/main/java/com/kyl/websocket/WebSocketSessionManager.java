package com.kyl.websocket;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Slf4j
@Component
public class WebSocketSessionManager {

    private final ConcurrentHashMap<String, CopyOnWriteArrayList<WebSocketSession>> userSessions = new ConcurrentHashMap<>();

    public void register(String userId, WebSocketSession session) {
        userSessions.computeIfAbsent(userId, k -> new CopyOnWriteArrayList<>()).add(session);
        log.info("WebSocket 连接注册: userId={}, 当前连接数={}", userId, getUserSessionCount(userId));
    }

    public void remove(WebSocketSession session) {
        userSessions.forEach((userId, sessions) -> {
            sessions.remove(session);
            if (sessions.isEmpty()) {
                userSessions.remove(userId);
            }
        });
        log.info("WebSocket 连接移除: sessionId={}", session.getId());
    }

    public void sendToUser(String userId, WebSocketMessage message) {
        List<WebSocketSession> sessions = userSessions.get(userId);
        if (sessions == null || sessions.isEmpty()) {
            return;
        }
        String json = message.toJson();
        for (WebSocketSession session : sessions) {
            sendMessage(session, json);
        }
    }

    public void sendToAll(WebSocketMessage message) {
        String json = message.toJson();
        userSessions.values().stream()
                .flatMap(List::stream)
                .forEach(session -> sendMessage(session, json));
    }

    public void broadcast(WebSocketMessage message, List<String> userIds) {
        for (String userId : userIds) {
            sendToUser(userId, message);
        }
    }

    public int getUserSessionCount(String userId) {
        List<WebSocketSession> sessions = userSessions.get(userId);
        return sessions == null ? 0 : sessions.size();
    }

    public int getTotalSessionCount() {
        return userSessions.values().stream().mapToInt(List::size).sum();
    }

    private void sendMessage(WebSocketSession session, String message) {
        try {
            if (session.isOpen()) {
                synchronized (session) {
                    session.sendMessage(new TextMessage(message));
                }
            }
        } catch (IOException e) {
            log.error("WebSocket 消息发送失败: sessionId={}", session.getId(), e);
        }
    }
}
