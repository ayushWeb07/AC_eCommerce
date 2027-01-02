package com.app.ecom.controllers;

import com.app.ecom.dtos.ClientResponseDto;
import com.app.ecom.dtos.categories.CategoryRequestDto;
import com.app.ecom.dtos.categories.CategoryResponseDto;
import com.app.ecom.dtos.categories.CategoryResponseWithProductsDto;
import com.app.ecom.dtos.categories.UpdateCategoryRequestDto;
import com.app.ecom.dtos.orders.*;
import com.app.ecom.services.orders.IOrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/orders", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@RequiredArgsConstructor
public class OrderController {
    private final IOrderService orderService;

    @GetMapping
    public ResponseEntity<List<OrderResponseDto>> findAllOrders() {
        List<OrderResponseDto> orders = this.orderService.findAllOrders();

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDto> findOrderById(@PathVariable("id") @UUID(message = "id must be present in valid format") String id) {
        OrderResponseDto orderResponse= this.orderService.findOrderById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(orderResponse);
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<OrderResponseWithProductsDto> findOrderByIdWithProducts(@PathVariable("id") @UUID(message = "id must be present in valid format") String id) {
        OrderResponseWithProductsDto orderResponse= this.orderService.findOrderByIdWithProducts(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(orderResponse);
    }

    @PostMapping
    public ResponseEntity<ClientResponseDto> createOrder(@Valid @RequestBody OrderRequestDto orderRequestDto) {
        this.orderService.createOrder(orderRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.CREATED.toString(),
                "Successfully created the new order"
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clientResponse);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ClientResponseDto> updateOrder(@PathVariable("id") @UUID(message = "id must be present in valid format") String id, @Valid @RequestBody UpdateOrderRequestDto updateOrderRequestDto) {
        this.orderService.updateOrder(id, updateOrderRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully updated the existing order"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ClientResponseDto> deleteOrder(@PathVariable("id") @UUID(message = "id must be present in valid format") String id) {
        this.orderService.deleteOrder(id);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully deleted the order"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }

    @PostMapping("/add-product")
    public ResponseEntity<ClientResponseDto> addProduct(@Valid @RequestBody AddProductDto addProductDto) {
        this.orderService.addProduct(addProductDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully added the product into the order"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }

    @PostMapping("/remove-product")
    public ResponseEntity<ClientResponseDto> removeProduct(@Valid @RequestBody RemoveProductDto removeProductDto) {
        this.orderService.removeProduct(removeProductDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully removed the product from the order"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }
}
