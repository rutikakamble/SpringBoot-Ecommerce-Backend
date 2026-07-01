package com.rutika.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rutika.ecommerce.entity.Payment;

public interface PaymentRepository
        extends JpaRepository<Payment, Integer> {

    List<Payment> findByCustomerOrder_UserEmail(
            String userEmail
    );

}