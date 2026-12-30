package com.app.ecom.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
@AllArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class CategoryEntity extends BaseEntity{
    @Column(name = "name", length = 255, nullable = false)
    private String name;

    @Column(name = "description", length = 3000, nullable = false, columnDefinition = "TEXT")
    private String description;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductEntity> products= new ArrayList<>();

    public void addProduct(ProductEntity product) {
        this.products.add(product);
        product.setCategory(this);
    }

    public void removeProduct(ProductEntity product) {
        this.products.remove(product);
        product.setCategory(null);
    }
}
