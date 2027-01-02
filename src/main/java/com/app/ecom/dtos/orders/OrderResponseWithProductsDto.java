package com.app.ecom.dtos.orders;

import com.app.ecom.dtos.products.ProductResponseDto;

import java.time.Instant;
import java.util.List;

public record OrderResponseWithProductsDto(
        String id,
        String status,
        List<ProductResponseDto> products,
        Instant createdAt,
        Instant updatedAt
) { }
