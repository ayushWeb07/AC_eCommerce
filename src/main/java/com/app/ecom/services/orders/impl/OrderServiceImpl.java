package com.app.ecom.services.orders.impl;

import com.app.ecom.dtos.orders.*;
import com.app.ecom.dtos.products.ProductResponseDto;
import com.app.ecom.entities.OrderEntity;
import com.app.ecom.entities.ProductEntity;
import com.app.ecom.exceptions.BadRequestException;
import com.app.ecom.exceptions.ResourceNotFoundException;
import com.app.ecom.mappers.OrderMapper;
import com.app.ecom.mappers.ProductMapper;
import com.app.ecom.repositories.OrderRepository;
import com.app.ecom.repositories.ProductRepository;
import com.app.ecom.services.orders.IOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements IOrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;
    private final ProductMapper productMapper;

    @Override
    public List<OrderResponseDto> findAllOrders() {
        List<OrderEntity> orderEntities = this.orderRepository.findAll();

        return orderEntities
                .stream()
                .map(this.orderMapper::toResponseDto)
                .toList();
    }

    @Override
    public OrderResponseDto findOrderById(String orderId) {
        OrderEntity orderEntity= this.orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Order not found with id: %s", orderId)));

        return this.orderMapper.toResponseDto(orderEntity);
    }

    @Override
    public OrderResponseWithProductsDto findOrderByIdWithProducts(String orderId) {
        OrderEntity orderEntity= this.orderRepository.findByIdWithProducts(orderId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Order not found with id: %s", orderId)));

        // fetch the product entities
        Set<ProductEntity> productEntities = orderEntity.getProducts();

        // transform to product dtos
        List<ProductResponseDto> productResponseDtos = productEntities
                .stream()
                .map(this.productMapper::toResponseDto)
                .toList();

        return this.orderMapper.toResponseWithProductsDto(orderEntity, productResponseDtos);
    }

    @Override
    public void createOrder(OrderRequestDto orderRequestDto) {
        OrderEntity newOrderEntity = this.orderMapper.toEntity(orderRequestDto);
        this.orderRepository.save(newOrderEntity);
    }

    @Override
    public void updateOrder(String orderId, UpdateOrderRequestDto updateOrderRequestDto) {
        // check if order even exists by such id
        OrderEntity existingOrderEntity= this.orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Order not found with id: %s", orderId)));

        if (updateOrderRequestDto.status() != null) {
            existingOrderEntity.setStatus(updateOrderRequestDto.status());
        }

        this.orderRepository.save(existingOrderEntity);
    }

    @Override
    public void deleteOrder(String orderId) {
        // check if order even exists by such id
        OrderEntity existingOrderEntity= this.orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Order not found with id: %s", orderId)));

        this.orderRepository.delete(existingOrderEntity);
    }

    @Override
    public void addProduct(AddProductDto addProductDto) {
        // check if order even exists by such id
        OrderEntity existingOrderEntity= this.orderRepository.findByIdWithProducts(addProductDto.orderId())
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Order not found with id: %s", addProductDto.orderId())));

        // check if product even exists by such id
        ProductEntity existingProductEntity= this.productRepository.findById(addProductDto.productId())
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Product not found with id: %s", addProductDto.productId())));

        // check if product already exists in that order
        if (existingOrderEntity.getProducts().contains(existingProductEntity)) {
            throw new BadRequestException("Order already contains such product");
        }

        existingOrderEntity.addProduct(existingProductEntity);
        this.orderRepository.save(existingOrderEntity);
    }

    @Override
    public void removeProduct(RemoveProductDto removeProductDto) {
        // check if order even exists by such id
        OrderEntity existingOrderEntity= this.orderRepository.findByIdWithProducts(removeProductDto.orderId())
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Order not found with id: %s", removeProductDto.orderId())));

        // check if product even exists by such id
        ProductEntity existingProductEntity= this.productRepository.findById(removeProductDto.productId())
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Product not found with id: %s", removeProductDto.productId())));

        // check if product even exists in that order
        if (!existingOrderEntity.getProducts().contains(existingProductEntity)) {
            throw new BadRequestException("Order does not contain such product");
        }

        existingOrderEntity.removeProduct(existingProductEntity);
        this.orderRepository.save(existingOrderEntity);
    }
}
