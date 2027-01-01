package com.app.ecom.mappers;

import com.app.ecom.dtos.categories.CategoryResponseDto;
import com.app.ecom.dtos.products.ProductRequestDto;
import com.app.ecom.dtos.products.ProductResponseDto;
import com.app.ecom.dtos.products.ProductResponseWithCategoryDto;
import com.app.ecom.entities.CategoryEntity;
import com.app.ecom.entities.ProductEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductEntity toEntity(ProductRequestDto productRequestDto, CategoryEntity category) {
        ProductEntity productEntity= new ProductEntity();
        productEntity.setName(productRequestDto.name());
        productEntity.setDescription(productRequestDto.description());
        productEntity.setPrice(productRequestDto.price());
        productEntity.setCategory(category);

        return productEntity;
    }

    public ProductResponseDto toResponseDto(ProductEntity productEntity) {
        return new ProductResponseDto(
                productEntity.getId(),
                productEntity.getName(),
                productEntity.getDescription(),
                productEntity.getPrice(),
                productEntity.getCreatedAt(),
                productEntity.getUpdatedAt()
        );
    }

    public ProductResponseWithCategoryDto toResponseWithCategoryDto(ProductEntity productEntity, CategoryResponseDto categoryResponse) {
        return new ProductResponseWithCategoryDto(
                productEntity.getId(),
                productEntity.getName(),
                productEntity.getDescription(),
                productEntity.getPrice(),
                categoryResponse,
                productEntity.getCreatedAt(),
                productEntity.getUpdatedAt()
        );
    }
}
