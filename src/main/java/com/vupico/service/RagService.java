package com.vupico.service;

import com.vupico.vector.InMemoryVectorStore;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RagService {

    private final ChatClient chatClient;
    private final InMemoryVectorStore vectorStore;

    public RagService(ChatClient.Builder chatClientBuilder, InMemoryVectorStore vectorStore) {
        this.chatClient = chatClientBuilder.build();
        this.vectorStore = vectorStore;
    }

    public String ask(String question) {
        List<String> contextDocs = vectorStore.similaritySearch(question, 2);
        String prompt = buildPrompt(question, contextDocs);

        return chatClient.prompt(prompt)
                .call()
                .content();
    }

    private String buildPrompt(String question, List<String> contextDocs) {
        return """
            You are an assistant answering questions using the provided context.
            If the answer is not contained in the context, respond with "I don't know."

            Context:
            %s

            Question:
            %s
            """.formatted(String.join("\n---\n", contextDocs), question);
    }
}
