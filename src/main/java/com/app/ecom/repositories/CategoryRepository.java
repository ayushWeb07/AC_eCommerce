package com.app.ecom.repositories;

import com.app.ecom.entities.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity, String> {
    @Query("SELECT DISTINCT c FROM CategoryEntity c LEFT JOIN FETCH c.products WHERE c.id = :categoryId")
    Optional<CategoryEntity> findByIdWithProducts(@Param("categoryId") String categoryId);
}
