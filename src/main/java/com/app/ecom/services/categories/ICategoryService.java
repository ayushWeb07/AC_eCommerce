package com.app.ecom.services.categories;

import com.app.ecom.dtos.categories.CategoryRequestDto;
import com.app.ecom.dtos.categories.CategoryResponseDto;
import com.app.ecom.dtos.categories.CategoryResponseWithProductsDto;
import com.app.ecom.dtos.categories.UpdateCategoryRequestDto;
import com.app.ecom.entities.CategoryEntity;

import java.util.List;

public interface ICategoryService {
    List<CategoryResponseDto> findAllCategories();
    CategoryResponseDto findCategoryById(String categoryId);
    void createCategory(CategoryRequestDto categoryRequestDto);
    void updateCategory(String categoryId, UpdateCategoryRequestDto updateCategoryRequestDto);
    void deleteCategory(String categoryId);
    CategoryResponseWithProductsDto findCategoryByIdWithProducts(String categoryId);
}
