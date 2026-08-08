package com.ragproject.ragproject.service;

import com.ragproject.ragproject.model.ProductCreatedDto;
import com.ragproject.ragproject.repository.VectorStoreRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ProductIndexingService {
    private static final Logger log = LoggerFactory.getLogger(ProductIndexingService.class);

    private final VectorStoreRepository vectorStoreRepository;

    public ProductIndexingService(VectorStoreRepository vectorStoreRepository) {
        this.vectorStoreRepository = vectorStoreRepository;
    }

    public void index(ProductCreatedDto productCreatedDto){
        Document document = Document.builder()
                .id(productCreatedDto.productId().toString())
                .text(toEmbeddableText(productCreatedDto))
                .metadata(Map.of(
                        VectorStoreRepository.METADATA_TYPE
                )
    }

}
