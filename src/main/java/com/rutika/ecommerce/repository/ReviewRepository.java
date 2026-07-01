package com.rutika.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rutika.ecommerce.entity.Review;

public interface ReviewRepository
        extends JpaRepository<Review, Integer> {

    List<Review> findByProduct_ProductId(
            Integer productId
    );

}