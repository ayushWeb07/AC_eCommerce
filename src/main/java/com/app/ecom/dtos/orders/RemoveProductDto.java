package com.app.ecom.dtos.orders;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.UUID;

public record RemoveProductDto(
    @NotBlank(message = "Order Id is required")
    @UUID(message = "Order Id must be a valid uuid")
    String orderId,

    @NotBlank(message = "Product Id is required")
    @UUID(message = "Product Id must be a valid uuid")
    String productId
) {}
