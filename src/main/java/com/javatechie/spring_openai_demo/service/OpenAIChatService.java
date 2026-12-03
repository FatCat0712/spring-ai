package com.javatechie.spring_openai_demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;

@Service
public class OpenAIChatService {
    private final ChatClient chatClient;

    private final RealTimeDataTool realTimeDataTool;

    public OpenAIChatService(
            ChatClient chatClient,
            RealTimeDataTool realTimeDataTool) {
        this.chatClient = chatClient;
        this.realTimeDataTool = realTimeDataTool;
    }

    public String askToAI(String message, String username) {
        return chatClient
                .prompt(message)
                .tools(realTimeDataTool)
                .advisors(advisorSpec ->
                        advisorSpec.param(ChatMemory.CONVERSATION_ID, username))
                .call()
                .content();
    }



}
