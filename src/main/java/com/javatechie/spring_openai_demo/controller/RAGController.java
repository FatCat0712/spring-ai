package com.javatechie.spring_openai_demo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rag")
public class RAGController {
    private final ChatClient chatClient;

    public RAGController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }


    /*
    * Total number of leave in javatechie ?
    * How many performance evaluation happen in javatechie ?
    * What employee benefits are provided at javatechie ?
    * */
    @GetMapping("/connect")
    public String connectToRagAI(@RequestParam String prompt, @RequestHeader String username) {

        return chatClient
                .prompt()
                .advisors(advisorSpec ->
                        advisorSpec.param(ChatMemory.CONVERSATION_ID, username)
                )
                .user(prompt)
                .call()
                .content();
    }
}
