package com.app.ecom.dtos.orders;

import jakarta.validation.constraints.Size;

public record UpdateOrderRequestDto(
    @Size(min = 5, max = 50, message = "Status must have 5-50 characters")
    String status
) {}
