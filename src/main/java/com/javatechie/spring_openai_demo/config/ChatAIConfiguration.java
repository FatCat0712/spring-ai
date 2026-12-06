package com.javatechie.spring_openai_demo.config;

import com.javatechie.spring_openai_demo.tools.ITSupportTicketTool;
import com.javatechie.spring_openai_demo.tools.RealTimeDataTool;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.util.List;

//import org.springframework.ai.ollama.OllamaChatModel;

@Configuration
public class ChatAIConfiguration {

     @Bean
     public List<ToolCallback> toolCallback(ITSupportTicketTool itSupportTicketTool, RealTimeDataTool realtimeDataTool) {
         return List.of(ToolCallbacks.from(itSupportTicketTool, realtimeDataTool));
     }

      @Bean
      public RestTemplate restTemplate() {
          return new RestTemplate();
      }




}
