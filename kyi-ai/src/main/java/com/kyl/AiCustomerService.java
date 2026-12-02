package com.kyl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Slf4j
@Service
/**
 * 基于 Spring AI ChatClient 的在线智能客服服务。
 * <p>按 userId 保留多轮对话上下文，并自动清理过期会话，避免内存无限增长。</p>
 */
public class AiCustomerService {

    private final ChatClient chatClient;
    private final ChatMemory chatMemory;

    public AiCustomerService(ChatClient chatClient, ChatMemory chatMemory) {
        this.chatClient = chatClient;
        this.chatMemory = chatMemory;
    }

    /**
     * 发起一次客服对话。
     *
     * @param userId   用户ID，同一用户内会保留上下文
     * @param question 用户问题
     * @return AI 客服回答
     */
    public String chat(String userId, String question) {
        try {
            return chatClient.prompt()
                    .user(question)
                    .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, userId))
                    .call()
                    .content();
        } catch (Exception e) {
            log.error("AI 客服对话异常, userId={}, question={}", userId, question, e);
            return "抱歉，客服系统暂时繁忙，请稍后再试或联系院内工作人员。";
        }
    }

    /**
     * 清空指定用户的多轮上下文。
     *
     * @param userId 用户ID
     */
    public void clearSession(String userId) {
        chatMemory.clear(userId);
        log.info("已清空会话上下文, userId={}", userId);
    }
}