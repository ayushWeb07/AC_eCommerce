package com.app.ecom.dtos.orders;

import java.time.Instant;

public record OrderResponseDto(
        String id,
        String status,
        Instant createdAt,
        Instant updatedAt
) { }
