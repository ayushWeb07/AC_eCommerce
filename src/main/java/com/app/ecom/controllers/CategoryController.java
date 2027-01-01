package com.app.ecom.controllers;

import com.app.ecom.dtos.ClientResponseDto;
import com.app.ecom.dtos.categories.CategoryRequestDto;
import com.app.ecom.dtos.categories.CategoryResponseDto;
import com.app.ecom.dtos.categories.CategoryResponseWithProductsDto;
import com.app.ecom.dtos.categories.UpdateCategoryRequestDto;
import com.app.ecom.services.categories.ICategoryService;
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
@RequestMapping(value = "/api/categories", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@RequiredArgsConstructor
public class CategoryController {
    private final ICategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<CategoryResponseDto>> findAllCategories() {
        List<CategoryResponseDto> categories = this.categoryService.findAllCategories();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> findCategoryById(@PathVariable("id") @UUID(message = "id must be present in valid format") String id) {
        CategoryResponseDto categoryResponse= this.categoryService.findCategoryById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(categoryResponse);
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<CategoryResponseWithProductsDto> findCategoryByIdWithProducts(@PathVariable("id") @UUID(message = "id must be present in valid format") String id) {
        CategoryResponseWithProductsDto categoryResponse= this.categoryService.findCategoryByIdWithProducts(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(categoryResponse);
    }

    @PostMapping
    public ResponseEntity<ClientResponseDto> createCategory(@Valid @RequestBody CategoryRequestDto categoryRequestDto) {
        this.categoryService.createCategory(categoryRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.CREATED.toString(),
                "Successfully created the new category"
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clientResponse);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ClientResponseDto> updateCategory(@PathVariable("id") @UUID(message = "id must be present in valid format") String id, @Valid @RequestBody UpdateCategoryRequestDto updateCategoryRequestDto) {
        this.categoryService.updateCategory(id, updateCategoryRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully updated the existing category"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ClientResponseDto> deleteCategory(@PathVariable("id") @UUID(message = "id must be present in valid format") String id) {
        this.categoryService.deleteCategory(id);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully deleted the category"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }
}
