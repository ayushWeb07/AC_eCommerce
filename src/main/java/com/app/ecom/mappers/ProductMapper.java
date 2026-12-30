package com.app.ecom.mappers;

import com.app.ecom.dtos.products.ProductRequestDto;
import com.app.ecom.dtos.products.ProductResponseDto;
import com.app.ecom.entities.CategoryEntity;
import com.app.ecom.entities.ProductEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductMapper {
    private final CategoryMapper categoryMapper;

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
                this.categoryMapper.toResponseDto(productEntity.getCategory()),
                productEntity.getCreatedAt(),
                productEntity.getUpdatedAt()
        );
    }
}
