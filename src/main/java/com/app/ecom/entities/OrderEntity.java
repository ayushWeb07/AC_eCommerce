package com.app.ecom.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "orders")
@AllArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class OrderEntity extends BaseEntity {
    @Column(name = "status", length = 50, nullable = false)
    private String status;

    @ManyToMany
    @JoinTable(
        name = "order_products",
        joinColumns = @JoinColumn(name = "order_id"),
        inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private Set<ProductEntity> products= new HashSet<>();

    public void addProduct(ProductEntity product) {
        this.products.add(product);
        product.getOrders().add(this);
    }

    public void removeProduct(ProductEntity product) {
        this.products.remove(product);
        product.getOrders().remove(this);
    }
}
