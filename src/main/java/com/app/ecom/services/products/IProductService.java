package com.app.ecom.services.products;

import com.app.ecom.dtos.products.ProductRequestDto;
import com.app.ecom.dtos.products.ProductResponseDto;
import com.app.ecom.dtos.products.ProductResponseWithCategoryDto;
import com.app.ecom.dtos.products.UpdateProductRequestDto;

import java.util.List;

public interface IProductService {
    List<ProductResponseDto> findAllProducts();
    ProductResponseDto findProductById(String productId);
    void createProduct(ProductRequestDto productRequestDto);
    void updateProduct(String productId, UpdateProductRequestDto updateProductRequestDto);
    void deleteProduct(String productId);
    List<ProductResponseDto> findProductsByCategoryId(String categoryId);
    ProductResponseWithCategoryDto findProductByIdWithCategory(String productId);
}
