package com.app.ecom.services.orders;

import com.app.ecom.dtos.orders.*;

import java.util.List;

public interface IOrderService {
    List<OrderResponseDto> findAllOrders();
    OrderResponseDto findOrderById(String orderId);
    OrderResponseWithProductsDto findOrderByIdWithProducts(String orderId);
    void createOrder(OrderRequestDto orderRequestDto);
    void updateOrder(String orderId, UpdateOrderRequestDto updateOrderRequestDto);
    void deleteOrder(String orderId);
    void addProduct(AddProductDto addProductDto);
    void removeProduct(RemoveProductDto removeProductDto);
}
 