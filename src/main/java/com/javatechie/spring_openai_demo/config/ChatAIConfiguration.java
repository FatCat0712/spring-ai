package com.javatechie.spring_openai_demo.config;

import com.javatechie.spring_openai_demo.rag.SimpleFilteringPostProcessor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.DefaultChatClientBuilder;
//import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.preretrieval.query.transformation.TranslationQueryTransformer;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ChatAIConfiguration {

    @Bean
    public ChatMemory chatMemory(JdbcChatMemoryRepository jdbcChatMemoryRepository) {
        return MessageWindowChatMemory.builder()
                .maxMessages(5)
                .chatMemoryRepository(jdbcChatMemoryRepository)
                .build();
    }

      @Bean
      public ChatClient chatClient(
              ChatClient.Builder chatClientBuilder,
              ChatMemory chatMemory,
              RetrievalAugmentationAdvisor retrievalAugmentationAdvisor
      ) {
          Advisor loggerAdvisor = new SimpleLoggerAdvisor();

          Advisor messageAdvisor = MessageChatMemoryAdvisor
                   .builder(chatMemory)
                   .build();

          return chatClientBuilder
                  .defaultAdvisors(List.of(loggerAdvisor, messageAdvisor, retrievalAugmentationAdvisor))
                  .build();
      }


      @Bean
      public RetrievalAugmentationAdvisor retrievalAugmentationAdvisor(
              VectorStore vectorStore,
              ChatClient.Builder chatClientBuilder
      ){
        return RetrievalAugmentationAdvisor.builder()
                /*
                * before retrieve the relevant documents from vector store based on the input query,
                * we can perform some pre-processing on the input query like translation
                * language detection, etc using query transformers.
                * Here we are using a pre-retrieval query transformer to translate the input query to English language
                * before performing retrieval on vector store
                * */
//                .queryTransformers(TranslationQueryTransformer.builder()
//                        .chatClientBuilder(chatClientBuilder)
//                        .targetLanguage("en")
//                        .build())
                .documentRetriever(VectorStoreDocumentRetriever.builder()
                        .vectorStore(vectorStore)
                        .topK(3)
                        .similarityThreshold(0.5)
                        .build())
//                .documentPostProcessors(new SimpleFilteringPostProcessor())
                .build();
      }

}
