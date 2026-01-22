package com.vupico.vector;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DocumentInitializer {

    private final InMemoryVectorStore vectorStore;

    public DocumentInitializer(InMemoryVectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void loadDocuments() {
        vectorStore.add("Spring AI is a framework for building AI-powered applications using Spring Boot.");
        vectorStore.add("RAG (Retrieval-Augmented Generation) combines semantic search with LLMs to provide grounded answers.");
        vectorStore.add("TextEmbeddingModel converts text into vector embeddings for semantic similarity search.");
    }
}
