package com.app.ecom.dtos.orders;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record OrderRequestDto(
    @NotBlank(message = "Status is required")
    @Size(min = 5, max = 50, message = "Status must have 5-50 characters")
    String status
) {}
