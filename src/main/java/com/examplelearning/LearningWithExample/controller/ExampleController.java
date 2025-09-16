package com.examplelearning.LearningWithExample.controller;

import com.examplelearning.LearningWithExample.dto.CategoryGroupDto;
import com.examplelearning.LearningWithExample.entity.Product;
import com.examplelearning.LearningWithExample.entity.UserDummy;
import com.examplelearning.LearningWithExample.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class ExampleController {

    private final ProductService productService;

    @GetMapping("/user")
    public UserDummy createUser(@RequestParam("name") String name, @RequestParam(value = "age",required = true, defaultValue = "0") int Myage){
        log.info("my name is: {} and myAge: {}",name,Myage);
        return UserDummy.builder()
                .name(name)
                .age(Myage)
                .build();
    }

    @GetMapping("/categoryType")
    public Page<Product> getAllProductWithCategory(@RequestParam(value = "category", defaultValue = "mobile") String category){
        Pageable pageable = PageRequest.of(0,5, Sort.by("quantity"));
        return productService.getProductWithCategory(category,pageable);
    }

    @GetMapping("/priceBetween")
    public Page<Product> getProductBetweenPrice(
            @RequestParam(value = "min", defaultValue = "200") Double minPrice,
            @RequestParam(value = "max",defaultValue = "1000000") Double maxPrice
            ){
        Pageable pageable = PageRequest.of(0,8);
        return productService.getAllProductPriceBetween(minPrice,maxPrice,pageable);
    }

    @GetMapping("/categoryCount")
    public List<CategoryGroupDto> countEachCategoryProduct(@RequestParam(value = "qty") Integer quantity){
        return productService.countEachCategoryProduct(quantity);
    }
}
