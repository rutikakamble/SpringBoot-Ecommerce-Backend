package com.rutika.ecommerce.entity;

import jakarta.persistence.*;

@Entity
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer reviewId;

    private String userEmail;

    @ManyToOne
    private Product product;

    private Integer rating;

    private String comment;

    public Integer getReviewId() {

        return reviewId;
    }

    public void setReviewId(
            Integer reviewId
    ) {

        this.reviewId = reviewId;
    }

    public String getUserEmail() {

        return userEmail;
    }

    public void setUserEmail(
            String userEmail
    ) {

        this.userEmail = userEmail;
    }

    public Product getProduct() {

        return product;
    }

    public void setProduct(
            Product product
    ) {

        this.product = product;
    }

    public Integer getRating() {

        return rating;
    }

    public void setRating(
            Integer rating
    ) {

        this.rating = rating;
    }

    public String getComment() {

        return comment;
    }

    public void setComment(
            String comment
    ) {

        this.comment = comment;
    }
}