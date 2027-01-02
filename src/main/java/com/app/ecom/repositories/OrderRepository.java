package com.app.ecom.repositories;

import com.app.ecom.entities.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, String> {
    @Query("SELECT DISTINCT o FROM OrderEntity o LEFT JOIN FETCH o.products WHERE o.id = :orderId")
    Optional<OrderEntity> findByIdWithProducts(@Param("orderId") String orderId);
}
