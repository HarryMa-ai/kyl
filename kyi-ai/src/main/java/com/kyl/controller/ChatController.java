package com.kyl.controller;

import com.kyl.AiCustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {

    @Autowired
    private AiCustomerService aiCustomerService;

    @GetMapping("/chat")
    public String chat(@RequestParam String userId,
                       @RequestParam String question) {
        return aiCustomerService.chat(userId, question);
    }
}
