package com.app.ecom.dtos.products;

import java.math.BigDecimal;

public record ProductRequestDto (
        String name,
        String description,
        BigDecimal price,
        String categoryId
) {}