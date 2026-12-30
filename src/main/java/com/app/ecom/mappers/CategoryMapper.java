package com.app.ecom.mappers;

import com.app.ecom.dtos.categories.CategoryRequestDto;
import com.app.ecom.dtos.categories.CategoryResponseDto;
import com.app.ecom.entities.CategoryEntity;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public CategoryEntity toEntity(CategoryRequestDto categoryRequestDto) {
        CategoryEntity categoryEntity= new CategoryEntity();
        categoryEntity.setName(categoryRequestDto.name());
        categoryEntity.setDescription(categoryRequestDto.description());

        return categoryEntity;
    }

    public CategoryResponseDto toResponseDto(CategoryEntity categoryEntity) {
        return new CategoryResponseDto(
            categoryEntity.getId(),
            categoryEntity.getName(),
            categoryEntity.getDescription(),
            categoryEntity.getCreatedAt(),
            categoryEntity.getUpdatedAt()
        );
    }

}
