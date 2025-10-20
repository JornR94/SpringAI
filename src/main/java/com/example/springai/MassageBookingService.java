package com.example.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class MassageBookingService {

    private final ChatClient chatClient;

    /**
     * Note: normally, you'd configure this _per_ conversation, not globally for a service.
     */
    private String conversationId;

    public MassageBookingService(ChatClient.Builder chatClientBuilder, ChatMemory chatMemory) {
        chatClient = chatClientBuilder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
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
}
