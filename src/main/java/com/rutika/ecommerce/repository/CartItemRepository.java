package com.rutika.ecommerce.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;

import com.rutika.ecommerce.entity.CartItem;

public interface CartItemRepository
        extends JpaRepository<CartItem,Integer>{

    List<CartItem> findByCart_Id(Integer cartId);
    
    void deleteByCart_Id(Integer cartId);

}