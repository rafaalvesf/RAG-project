package com.ragproject.ragproject.controller;

import com.ragproject.ragproject.demo.SampleEvents;
import com.ragproject.ragproject.model.OrderCreatedDto;
import com.ragproject.ragproject.model.ProductCreatedDto;
import com.ragproject.ragproject.service.OrderIndexingService;
import com.ragproject.ragproject.service.ProductIndexingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
    public String indexCatalog() {
        List<ProductCreatedDto> catalog = SampleEvents.catalog();
        catalog.forEach(productIndexingService::index);
        return "Indexed " + catalog.size() + " tours into the vector store.";
    }

    @PostMapping("/products")
    public String indexProduct(@RequestBody ProductCreatedDto productCreatedDto) {
        productIndexingService.index(productCreatedDto);
        return "Indexed tour '" + productCreatedDto.name() + "'.";
    }

    @PostMapping("/orders/sample")
    public String recommendForSampleOrder() {
        return process(SampleEvents.sampleOrder());
    }

    @PostMapping("/orders")
    public String recommend(@RequestBody OrderCreatedDto orderCreatedDto) {
        return process(orderCreatedDto);
    }

    private String process(OrderCreatedDto orderCreatedDto) {
        orderIndexingService.index(orderCreatedDto);
        return recommendationService.recommendFor(orderCreatedDto);
    }
}
}
