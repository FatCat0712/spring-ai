package com.javatechie.spring_openai_demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    @Autowired
    private ChatClient chatClient;

    public String chatWithAI(String message) {
        return chatClient.prompt(message)
                .call()
                .content();
    }
}
