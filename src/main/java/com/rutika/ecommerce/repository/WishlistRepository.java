package com.rutika.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rutika.ecommerce.entity.Wishlist;

public interface WishlistRepository
        extends JpaRepository<Wishlist, Integer> {

    List<Wishlist> findByUserEmail(
            String userEmail
    );

}