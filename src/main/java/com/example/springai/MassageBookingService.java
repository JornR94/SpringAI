package com.example.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class MassageBookingService {

    private final ChatClient chatClient;

    public MassageBookingService(ChatClient.Builder chatClientBuilder) {
        chatClient = chatClientBuilder.build();
    }

    public String askQuestion(String question) {
        String result = chatClient
                .prompt()
                .user(message -> message.text(question))
                .call()
                .content();
        IO.println("MassageBookingService returning answer: %s".formatted(result));
        return result;
    }
}
