package com.ragproject.ragproject.model;

import java.util.UUID;

public record OrderCreatedDto(
    UUID orderId,
    UUID customerId,
    String orderName,
    String orderLocation
)
{

}
