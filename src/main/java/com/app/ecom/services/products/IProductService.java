package com.app.ecom.services.products;

import com.app.ecom.dtos.categories.CategoryRequestDto;
import com.app.ecom.dtos.categories.CategoryResponseDto;
import com.app.ecom.dtos.products.ProductRequestDto;
import com.app.ecom.dtos.products.ProductResponseDto;

import java.util.List;

public interface IProductService {
    List<ProductResponseDto> findAllProducts();
    ProductResponseDto findProductById(String productId);
    void createProduct(ProductRequestDto productRequestDto);
    void updateProduct(String productId, ProductRequestDto productRequestDto);
    void deleteProduct(String productId);
}
