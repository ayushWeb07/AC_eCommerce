package com.app.ecom.mappers;

import com.app.ecom.dtos.orders.OrderRequestDto;
import com.app.ecom.dtos.orders.OrderResponseDto;
import com.app.ecom.dtos.orders.OrderResponseWithProductsDto;
import com.app.ecom.dtos.products.ProductResponseDto;
import com.app.ecom.entities.OrderEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {

    public OrderEntity toEntity(OrderRequestDto orderRequestDto) {
        OrderEntity orderEntity= new OrderEntity();
        orderEntity.setStatus(orderRequestDto.status());

        return orderEntity;
    }

    public OrderResponseDto toResponseDto(OrderEntity orderEntity) {
        return new OrderResponseDto(
            orderEntity.getId(),
            orderEntity.getStatus(),
            orderEntity.getCreatedAt(),
            orderEntity.getUpdatedAt()
        );
    }

    public OrderResponseWithProductsDto toResponseWithProductsDto(OrderEntity orderEntity, List<ProductResponseDto> products) {
        return new OrderResponseWithProductsDto(
            orderEntity.getId(),
            orderEntity.getStatus(),
            products,
            orderEntity.getCreatedAt(),
            orderEntity.getUpdatedAt()
        );
    }
}
