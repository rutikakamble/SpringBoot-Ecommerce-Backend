package com.rutika.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rutika.ecommerce.entity.Product;
import com.rutika.ecommerce.entity.Review;
import com.rutika.ecommerce.repository.ProductRepository;
import com.rutika.ecommerce.repository.ReviewRepository;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ProductRepository productRepository;

    public Review addReview(
            String userEmail,
            Integer productId,
            Integer rating,
            String comment
    ) {

        Product product = productRepository
                .findById(productId)

                .orElseThrow(
                        () -> new RuntimeException(
                                "Product not found"
                        )
                );

        Review review = new Review();

        review.setUserEmail(
                userEmail
        );

        review.setProduct(
                product
        );

        review.setRating(
                rating
        );

        review.setComment(
                comment
        );

        return reviewRepository.save(
                review
        );
    }

    public List<Review> getReviews(
            Integer productId
    ) {

        return reviewRepository
                .findByProduct_ProductId(
                        productId
                );
    }
}