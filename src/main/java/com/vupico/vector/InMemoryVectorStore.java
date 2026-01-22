package com.vupico.vector;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class InMemoryVectorStore {

    private final EmbeddingModel embeddingModel;
    private final List<StoredDocument> documents = new ArrayList<>();

    public InMemoryVectorStore(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    public void add(String content) {
        float[] embedding = embeddingModel.embed(content);
        documents.add(new StoredDocument(content, embedding));
    }

    public List<String> similaritySearch(String query, int topK) {
        float[] queryEmbedding = embeddingModel.embed(query);

        return documents.stream()
                .sorted((a, b) -> Double.compare(
                        cosineSimilarity(b.embedding(), queryEmbedding),
                        cosineSimilarity(a.embedding(), queryEmbedding)
                ))
                .limit(topK)
                .map(StoredDocument::content)
                .toList();
    }

    private double cosineSimilarity(float[] v1, float[] v2) {
        double dot = 0.0, norm1 = 0.0, norm2 = 0.0;
        for (int i = 0; i < v1.length; i++) {
            dot += v1[i] * v2[i];
            norm1 += v1[i] * v1[i];
            norm2 += v2[i] * v2[i];
        }
        return dot / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }

    private record StoredDocument(String content, float[] embedding) {}
}
