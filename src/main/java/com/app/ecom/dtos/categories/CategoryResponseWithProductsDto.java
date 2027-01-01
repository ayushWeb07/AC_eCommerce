package com.app.ecom.dtos.categories;

import com.app.ecom.dtos.products.ProductResponseDto;

import java.time.Instant;
import java.util.List;

public record CategoryResponseWithProductsDto(
        String id,
        String name,
        String description,
        List<ProductResponseDto> products,
        Instant createdAt,
        Instant updatedAt
) { }
