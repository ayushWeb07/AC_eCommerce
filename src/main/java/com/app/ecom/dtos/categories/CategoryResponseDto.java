package com.app.ecom.dtos.categories;

import java.time.Instant;

public record CategoryResponseDto(
        String id,
        String name,
        String description,
        Instant createdAt,
        Instant updatedAt
) { }
