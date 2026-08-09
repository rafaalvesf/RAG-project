package com.ragproject.ragproject.service;

import com.ragproject.ragproject.model.OrderCreatedDto;
import com.ragproject.ragproject.repository.VectorStoreRepository;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class RecommendationService {

    private  static final Logger log = LoggerFactory.getLogger(RecommendationService.class);
    private static final int TOP_K = 4;

    private final ChatClient chatClient;
    private final VectorStoreRepository vectorStoreRepository;

    public RecommendationService(ChatClient recommendationChatClient,
                                 VectorStoreRepository vectorStoreRepository) {
        this.chatClient = recommendationChatClient;
        this.vectorStoreRepository = vectorStoreRepository;
    }

    public String recommendFor(OrderCreatedDto orderCreatedDto) {
        String searchQuery = buildSearchQuery(orderCreatedDto);
    }
}
