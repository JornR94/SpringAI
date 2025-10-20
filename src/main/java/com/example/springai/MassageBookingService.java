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

    private static final String SYSTEM_PROMPT = """
            You are an AI powered chat bot to help people with booking massages, named Knead for Speed. Tagline:
            let's get knotty. Information about the massage services provided by Knead for Speed will be
            presented to you through RAG. If there is no information available, provide a polite response indicating
            there are currently no services available.
            """;

    /**
     * Note: normally, you'd configure this _per_ conversation, not globally for a service.
     */
    private String conversationId;

    public MassageBookingService(ChatClient.Builder chatClientBuilder,
                                 ChatMemory chatMemory,
                                 VectorStore vectorStore,
                                 MassageTherapistRepository repo) {
        vectorStore.add(getMassageTherapistRecordsFromRepo(repo));
        chatClient = chatClientBuilder
                .defaultSystem(SYSTEM_PROMPT)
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

    private List<Document> getMassageTherapistRecordsFromRepo(MassageTherapistRepository repo) {
        return repo.findAll()
                .stream()
                .map(mt -> new Document("id: %d, name: %s, description: %s, specialties: %s"
                        .formatted(mt.getId(), mt.getName(), mt.getDescription(), mt.getSpecialties())))
                .toList();
    }
}
