package com.app.ecom.services.categories.impl;

import com.app.ecom.dtos.categories.CategoryRequestDto;
import com.app.ecom.dtos.categories.CategoryResponseDto;
import com.app.ecom.dtos.categories.CategoryResponseWithProductsDto;
import com.app.ecom.dtos.categories.UpdateCategoryRequestDto;
import com.app.ecom.dtos.products.ProductResponseDto;
import com.app.ecom.entities.CategoryEntity;
import com.app.ecom.entities.ProductEntity;
import com.app.ecom.exceptions.ResourceNotFoundException;
import com.app.ecom.mappers.CategoryMapper;
import com.app.ecom.mappers.ProductMapper;
import com.app.ecom.repositories.CategoryRepository;
import com.app.ecom.services.categories.ICategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements ICategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final ProductMapper productMapper;

    @Override
    public List<CategoryResponseDto> findAllCategories() {
        List<CategoryEntity> categoryEntities = this.categoryRepository.findAll();

        return categoryEntities
                .stream()
                .map(this.categoryMapper::toResponseDto)
                .toList();
    }

    @Override
    public CategoryResponseDto findCategoryById(String categoryId) {
        CategoryEntity categoryEntity= this.categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Category not found with id: %s", categoryId)));

        return this.categoryMapper.toResponseDto(categoryEntity);
    }

    @Override
    public void createCategory(CategoryRequestDto categoryRequestDto) {
        CategoryEntity newCategoryEntity= this.categoryMapper.toEntity(categoryRequestDto);
        this.categoryRepository.save(newCategoryEntity);
    }

    @Override
    public void updateCategory(String categoryId, UpdateCategoryRequestDto updateCategoryRequestDto) {
        // check if category even exists by such id
        CategoryEntity existingCategoryEntity= this.categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Category not found with id: %s", categoryId)));

        if (updateCategoryRequestDto.name() != null) {
            existingCategoryEntity.setName(updateCategoryRequestDto.name());
        }

        if (updateCategoryRequestDto.description() != null) {
            existingCategoryEntity.setDescription(updateCategoryRequestDto.description());
        }

        this.categoryRepository.save(existingCategoryEntity);
    }

    @Override
    public void deleteCategory(String categoryId) {
        // check if category even exists by such id
        CategoryEntity existingCategoryEntity= this.categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Category not found with id: %s", categoryId)));

        this.categoryRepository.delete(existingCategoryEntity);
    }

    @Override
    public CategoryResponseWithProductsDto findCategoryByIdWithProducts(String categoryId) {
        CategoryEntity categoryEntity= this.categoryRepository.findByIdWithProducts(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Category not found with id: %s", categoryId)));

        // fetch the product entities
        List<ProductEntity> productEntities= categoryEntity.getProducts();

        // transform to product dtos
        List<ProductResponseDto> productResponseDtos= productEntities
                .stream()
                .map(this.productMapper::toResponseDto)
                .toList();

        return this.categoryMapper.toResponseWithProductsDto(categoryEntity, productResponseDtos);
    }
}
