package com.rutika.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rutika.ecommerce.entity.OrderItem;

public interface OrderItemRepository
        extends JpaRepository<OrderItem, Integer> {

}