package com.examplelearning.LearningWithExample.repository;

import com.examplelearning.LearningWithExample.dto.CategoryGroupDto;
import com.examplelearning.LearningWithExample.entity.Product;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    Page<Product> findByCategoryContainingIgnoreCase(String category, Pageable pageable);

    Page<Product> findByPriceBetween(Double minPrice, Double maxPrice, Pageable pageable);


    @Query("""
            SELECT new com.examplelearning.LearningWithExample.dto.CategoryGroupDto(p.category, count(p))
            FROM Product p
            WHERE p.quantity < :quantity
            GROUP BY p.category
            """)
    List<CategoryGroupDto> countCategoryTypeItemLessThanQuantity(@Param("quantity") Integer quantity);
}
