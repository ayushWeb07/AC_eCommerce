package com.app.ecom.services.products.impl;

import com.app.ecom.dtos.products.ProductRequestDto;
import com.app.ecom.dtos.products.ProductResponseDto;
import com.app.ecom.entities.CategoryEntity;
import com.app.ecom.entities.ProductEntity;
import com.app.ecom.exceptions.ResourceNotFoundException;
import com.app.ecom.mappers.CategoryMapper;
import com.app.ecom.mappers.ProductMapper;
import com.app.ecom.repositories.CategoryRepository;
import com.app.ecom.repositories.ProductRepository;
import com.app.ecom.services.products.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponseDto> findAllProducts() {
        List<ProductEntity> productEntities = this.productRepository.findAll();

        return productEntities
                .stream()
                .map(this.productMapper::toResponseDto)
                .toList();
    }

    @Override
    public ProductResponseDto findProductById(String productId) {
        ProductEntity productEntity= this.productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Product not found with id: %s", productId)));

        return this.productMapper.toResponseDto(productEntity);
    }

    @Override
    public void createProduct(ProductRequestDto productRequestDto) {
        // check if category even exists by such id
        CategoryEntity categoryEntity= this.categoryRepository.findById(productRequestDto.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Category not found with id: %s", productRequestDto.categoryId())));

        ProductEntity newProductEntity= this.productMapper.toEntity(productRequestDto, categoryEntity);
        this.productRepository.save(newProductEntity);
    }

    @Override
    public void updateProduct(String productId, ProductRequestDto productRequestDto) {
        // check if product even exists by such id
        ProductEntity existingProductEntity= this.productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Product not found with id: %s", productId)));

        if (productRequestDto.name() != null) {
            existingProductEntity.setName(productRequestDto.name());
        }

        if (productRequestDto.description() != null) {
            existingProductEntity.setDescription(productRequestDto.description());
        }

        if (productRequestDto.price() != null) {
            existingProductEntity.setPrice(productRequestDto.price());
        }

        if (productRequestDto.categoryId() != null) {
            // check if category even exists by such id
            CategoryEntity existingCategoryEntity= this.categoryRepository.findById(productRequestDto.categoryId())
                    .orElseThrow(() -> new ResourceNotFoundException(String.format("Category not found with id: %s", productRequestDto.categoryId())));

            existingProductEntity.setCategory(existingCategoryEntity);
        }

        this.productRepository.save(existingProductEntity);
    }

    @Override
    public void deleteProduct(String productId) {
    // check if product even exists by such id
    ProductEntity existingProductEntity= this.productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Product not found with id: %s", productId)));

        this.productRepository.delete(existingProductEntity);
    }

    @Override
    public List<ProductResponseDto> findProductsByCategoryId(String categoryId) {
        // check if category even exists by such id
        this.categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Category not found with id: %s", categoryId)));

        List<ProductEntity> productEntities = this.productRepository.findAllByCategoryId(categoryId);

        return productEntities
                .stream()
                .map(this.productMapper::toResponseDto)
                .toList();
    }
}
