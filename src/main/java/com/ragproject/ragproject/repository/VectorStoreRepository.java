package com.ragproject.ragproject.repository;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class VectorStoreRepository {

    public static final String METADATA_TYPE = "type";
    public static final String METADATA_CUSTOMER_ID = "customerId";
    public static final String TYPE_PRODUCT = "product";
    public static final String TYPE_ORDER_HISTORY = "order_history";

    private final VectorStore vectorStore;

    public VectorStoreRepository(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void save(Document document) {
        vectorStore.add(List.of(document));
    }

    public List<Document> findSimilarProducts(String query, int topK) {
        String filter = "%s == '%s'".formatted(METADATA_TYPE, TYPE_PRODUCT);
        return search(query, topK, filter);
    }

    public List<Document> findCustomerHistory(UUID customerId, String query, int topK) {
        String filter = "%s == '%s' && %s == '%s'".formatted(
                METADATA_TYPE, TYPE_ORDER_HISTORY, METADATA_CUSTOMER_ID, customerId);
        return search(query, topK, filter);
    }

    private List<Document> search(String query, int topK, String filterExpression) {
        return vectorStore.similaritySearch(SearchRequest.builder()
                .query(query)
                .topK(topK)
                .filterExpression(filterExpression)
                .build());
    }
}
