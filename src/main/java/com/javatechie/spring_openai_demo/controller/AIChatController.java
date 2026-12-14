package com.javatechie.spring_openai_demo.controller;

import com.javatechie.spring_openai_demo.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AIChatController {
    @Autowired
    private ChatService chatService;

    public String chatWithAI(String message) {
        return chatService.chatWithAI(message);
    }
}
