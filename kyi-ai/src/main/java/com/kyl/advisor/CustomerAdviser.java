package com.kyl.advisor;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class CustomerAdviser implements ChatMemory {

    private static final String KEY_PREFIX = "chat:memory:";
    private static final int MAX_MESSAGES = 20;
    private static final long TTL_DAYS = 7;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    private final ObjectMapper objectMapper;

    public CustomerAdviser() {
        this.objectMapper = new ObjectMapper();
        // 允许接口/抽象类反序列化: 写入时嵌入 @class 类型信息
        this.objectMapper.activateDefaultTyping(
                BasicPolymorphicTypeValidator.builder().build(),
                ObjectMapper.DefaultTyping.NON_FINAL
        );
    }

    @Override
    public void add(String userId, List<Message> list) {
        String key = KEY_PREFIX + userId;

        List<Message> windowed = list;
        if (list.size() > MAX_MESSAGES) {
            windowed = new ArrayList<>(
                    list.subList(list.size() - MAX_MESSAGES, list.size()));
        }

        try {
            String json = objectMapper.writeValueAsString(windowed);
            stringRedisTemplate.opsForValue()
                    .set(key, json, Duration.ofDays(TTL_DAYS));
        } catch (JsonProcessingException e) {
            log.error("序列化会话消息失败, userId={}", userId, e);
        }
    }

    @Override
    public List<Message> get(String userId) {
        String json = stringRedisTemplate.opsForValue().get(KEY_PREFIX + userId);
        if (json == null || json.isEmpty()) {
            return List.of();
        }
        try {
            return objectMapper.readValue(json, new TypeReference<List<Message>>() {});
        } catch (JsonProcessingException e) {
            log.error("反序列化会话消息失败, userId={}", userId, e);
            return List.of();
        }
    }

    @Override
    public void clear(String userId) {
        stringRedisTemplate.delete(KEY_PREFIX + userId);
    }
}
