package com.example.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MassageBookingService {

    private final ChatClient chatClient;

    /**
     * Note: normally, you'd configure this _per_ conversation, not globally for a service.
     */
    private String conversationId;

    public MassageBookingService(ChatClient.Builder chatClientBuilder, ChatMemory chatMemory, VectorStore vectorStore) {
        vectorStore.add(getTestDocuments());
        chatClient = chatClientBuilder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultAdvisors(new QuestionAnswerAdvisor(vectorStore))
                .build();
        conversationId = UUID.randomUUID().toString();
    }

    public String askQuestion(String question, String zoneId) {
        String q = question + " (IANA-formatted zone ID: " + zoneId + ")";
        String result = chatClient
                .prompt()
                .tools(new DateTimeTool())
                .user(message -> message.text(q))
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();
        IO.println("MassageBookingService returning answer: %s".formatted(result));
        return result;
    }

    private List<Document> getTestDocuments() {
        return List.of(
                new Document("id: 1, name: Henk, description: Deep tissue massages"),
                new Document("id: 2, name: Truus, description: Foot massages"),
                new Document("id: 3, name: Corrie, description: Back massages"));
    }
}
