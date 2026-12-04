package com.javatechie.spring_openai_demo.service;

import com.javatechie.spring_openai_demo.tools.ITSupportTicket;
import com.javatechie.spring_openai_demo.tools.RealTimeDataTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
public class OpenAIChatService {
    private final ChatClient chatClient;

    private final RealTimeDataTool realTimeDataTool;

    private final ITSupportTicket itSupportTicket;

    public OpenAIChatService(
            ChatClient chatClient,
            RealTimeDataTool realTimeDataTool,
            ITSupportTicket itSupportTicket) {
        this.chatClient = chatClient;
        this.realTimeDataTool = realTimeDataTool;
        this.itSupportTicket = itSupportTicket;
    }

    public String askToAI(String message) {
        return chatClient
                .prompt(message)
                .system("""
                        You are an IT support assistant.
                        Help users create, update, and manage support tickets.
                        Extract details like email, issue and ticket id from user input.
                        """)
                .tools(realTimeDataTool, itSupportTicket)
                .call()
                .content();
    }



}
