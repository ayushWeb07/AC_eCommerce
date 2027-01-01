package com.app.ecom.dtos.products;

import com.app.ecom.dtos.categories.CategoryResponseDto;

import java.math.BigDecimal;
import java.time.Instant;

public record ProductResponseWithCategoryDto(
        String id,
        String name,
        String description,
        BigDecimal price,
        CategoryResponseDto category,
        Instant createdAt,
        Instant updatedAt
) { }
