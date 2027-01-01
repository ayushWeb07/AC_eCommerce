package com.app.ecom.controllers;

import com.app.ecom.dtos.ClientResponseDto;
import com.app.ecom.dtos.products.ProductRequestDto;
import com.app.ecom.dtos.products.ProductResponseDto;
import com.app.ecom.dtos.products.ProductResponseWithCategoryDto;
import com.app.ecom.dtos.products.UpdateProductRequestDto;
import com.app.ecom.services.products.IProductService;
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
@RequestMapping(value = "/api/products", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@RequiredArgsConstructor
public class ProductController {
    private final IProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> findAllProducts(@RequestParam(name = "categoryId", required = false) @UUID(message = "Category id must be in valid format") String categoryId) {
        List<ProductResponseDto> products = categoryId == null ? this.productService.findAllProducts() : this.productService.findProductsByCategoryId(categoryId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> findProductById(@PathVariable("id") @UUID(message = "id must be present in valid format") String id) {
        ProductResponseDto productResponse= this.productService.findProductById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(productResponse);
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<ProductResponseWithCategoryDto> findProductByIdWithCategory(@PathVariable("id") @UUID(message = "id must be present in valid format") String id) {
        ProductResponseWithCategoryDto productResponse= this.productService.findProductByIdWithCategory(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(productResponse);
    }

    @PostMapping
    public ResponseEntity<ClientResponseDto> createProduct(@Valid @RequestBody ProductRequestDto productRequestDto) {
        this.productService.createProduct(productRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.CREATED.toString(),
                "Successfully created the new product"
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clientResponse);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ClientResponseDto> updateProduct(@PathVariable("id") @UUID(message = "id must be present in valid format") String id, @Valid @RequestBody UpdateProductRequestDto updateProductRequestDto) {
        this.productService.updateProduct(id, updateProductRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully updated the existing product"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ClientResponseDto> deleteProduct(@PathVariable("id") @UUID(message = "id must be present in valid format") String id) {
        this.productService.deleteProduct(id);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully deleted the product"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }
}
