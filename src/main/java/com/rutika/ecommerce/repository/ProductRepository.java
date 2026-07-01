package com.rutika.ecommerce.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.rutika.ecommerce.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{

    Page<Product> findAll(Pageable pageable);
    
    List<Product> findByBrand(String brand);
    
    List<Product> findByPriceLessThan(Double price);
    
    List<Product> findByCategory(String category);
    
    List<Product> findByProductNameContaining(String productName);
    
    List<Product> findByCategoryAndPriceLessThan(String category, Double price);

}