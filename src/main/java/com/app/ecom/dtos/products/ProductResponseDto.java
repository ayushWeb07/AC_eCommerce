package com.app.ecom.dtos.products;

import java.math.BigDecimal;
import java.time.Instant;

public record ProductResponseDto (
        String id,
        String name,
        String description,
        BigDecimal price,
        Instant createdAt,
        Instant updatedAt
) { }
