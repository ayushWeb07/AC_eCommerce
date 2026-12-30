package com.app.ecom.dtos.categories;

import java.time.Instant;

public record CategoryRequestDto(
        String name,
        String description
) { }
