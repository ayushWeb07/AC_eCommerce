package com.app.ecom.dtos.products;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.UUID;

import java.math.BigDecimal;

public record UpdateProductRequestDto(
        @Size(min = 10, max = 255, message = "Name must have 10-255 characters")
        String name,

        @Size(min = 500, max = 3000, message = "Description must have 500-3000 characters")
        String description,

        BigDecimal price,

        @UUID(message = "Category Id must be a valid uuid")
        String categoryId
) {}