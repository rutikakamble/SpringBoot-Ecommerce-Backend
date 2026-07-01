package com.rutika.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rutika.ecommerce.entity.Review;
import com.rutika.ecommerce.service.ReviewService;

@RestController
@RequestMapping("/review")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping("/add")
    public Review addReview(

            @RequestParam String userEmail,

            @RequestParam Integer productId,

            @RequestParam Integer rating,

            @RequestParam String comment

    ) {

        return reviewService.addReview(
                userEmail,
                productId,
                rating,
                comment
        );
    }

    @GetMapping("/view")
    public List<Review> getReviews(

            @RequestParam Integer productId

    ) {

        return reviewService.getReviews(
                productId
        );
    }
}