package com.ragproject.ragproject.controller;

import com.ragproject.ragproject.demo.SampleEvents;
import com.ragproject.ragproject.model.ProductCreatedDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/recommendation")
public class RecommendationController {

    private final ProductIndexingService productIndexingService;
    private final RecommendationService recommendationService;
    private final OrderIndexingService orderIndexingService;

    public RecommendationDemoController(ProductIndexingService productIndexingService,
                                        RecommendationService recommendationService,
                                        OrderIndexingService orderIndexingService) {
        this.productIndexingService = productIndexingService;
        this.recommendationService = recommendationService;
        this.orderIndexingService = orderIndexingService;
    }

    @PostMapping("/index-catalog")
    public String indexCatalog(){
        List<ProductCreatedDto> catalog = SampleEvents.catalog();
        catalog.forEach(productIndexingService::index);
        return "Indexed " + catalog.size() + " tours into the vector store.";
    }
}
