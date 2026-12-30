package com.app.ecom.dtos.categories;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record CategoryRequestDto(
        @NotBlank(message = "Name is required")
        @Size(min = 10, max = 255, message = "Name must have 10-255 characters")
        String name,

        @NotBlank(message = "Description is required")
        @Size(min = 500, max = 3000, message = "Description must have 500-3000 characters")
        String description
) { }
