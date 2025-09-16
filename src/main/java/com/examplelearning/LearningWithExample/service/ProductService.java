package com.examplelearning.LearningWithExample.service;

import com.examplelearning.LearningWithExample.dto.CategoryGroupDto;
import com.examplelearning.LearningWithExample.entity.Product;
import com.examplelearning.LearningWithExample.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Page<Product> getProductWithCategory(String category, Pageable pageable) {
        return productRepository.findByCategoryContainingIgnoreCase(category,pageable);
    }

    public Page<Product> getAllProductPriceBetween(Double minPrice, Double maxPrice, Pageable pageable) {
        return productRepository.findByPriceBetween(minPrice,maxPrice,pageable);
    }

    public List<CategoryGroupDto> countEachCategoryProduct(Integer quantity) {
        return productRepository.countCategoryTypeItemLessThanQuantity(quantity);
    }
}
