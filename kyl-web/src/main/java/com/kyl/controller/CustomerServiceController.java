package com.kyl.controller;

import com.kyl.base.ResponseResult;
import com.kyl.utils.UserThreadLocal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 在线智能客服接口（代理到 kyi-ai 服务）.
 */
@Slf4j
@Tag(name = "在线客服", description = "基于 Spring AI 的在线智能客服")
@RestController
@RequestMapping("/customerService")
public class CustomerServiceController {

    private static final String AI_API = "http://localhost:9996/api/chat";

    private final RestTemplate restTemplate = new RestTemplate();

    @Operation(summary = "智能客服对话")
    @PostMapping("/chat")
    public ResponseResult<Map<String, Object>> chat(@RequestBody Map<String, String> body) {
        String question = body.get("question");
        Long userId = UserThreadLocal.getMgtUserId();
        String uid = userId != null ? userId.toString() : "anonymous";

        String answer;
        try {
            answer = restTemplate.getForObject(
                    AI_API + "?userId={userId}&question={question}",
                    String.class, uid, question);
        } catch (Exception e) {
            log.error("AI 客服调用失败, userId={}", uid, e);
            answer = "抱歉，客服系统暂时繁忙，请稍后再试或联系院内工作人员。";
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("userId", uid);
        result.put("answer", answer);
        result.put("replyTime", LocalDateTime.now());
        return ResponseResult.success(result);
    }
}
