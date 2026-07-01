package com.rutika.ecommerce.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "wishlist")
public class Wishlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer wishlistId;

    private String userEmail;

    @ManyToOne
    private Product product;

    public Integer getWishlistId() {

        return wishlistId;
    }

    public void setWishlistId(Integer wishlistId) {

        this.wishlistId = wishlistId;
    }

    public String getUserEmail() {

        return userEmail;
    }

    public void setUserEmail(String userEmail) {

        this.userEmail = userEmail;
    }

    public Product getProduct() {

        return product;
    }

    public void setProduct(Product product) {

        this.product = product;
    }
}