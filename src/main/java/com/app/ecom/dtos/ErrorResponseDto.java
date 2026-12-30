package com.app.ecom.dtos;

import java.time.LocalDateTime;

public record ErrorResponseDto(
        String errorCode,
        String message,
        String apiPath,
        LocalDateTime timestamp
) { }
