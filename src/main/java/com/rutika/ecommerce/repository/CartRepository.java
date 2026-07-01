package com.rutika.ecommerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rutika.ecommerce.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Integer> {

    Optional<Cart> findByUserEmail(String userEmail);

}