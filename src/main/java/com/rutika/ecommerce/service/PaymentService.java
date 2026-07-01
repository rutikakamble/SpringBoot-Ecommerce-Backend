package com.rutika.ecommerce.service;

import java.time.LocalDateTime;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rutika.ecommerce.entity.CustomerOrder;
import com.rutika.ecommerce.entity.Payment;
import com.rutika.ecommerce.repository.CustomerOrderRepository;
import com.rutika.ecommerce.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private CustomerOrderRepository customerOrderRepository;

    public Payment payOrder(
            Integer orderId
    ) {

        CustomerOrder order =
                customerOrderRepository

                .findById(orderId)

                .orElseThrow(
                        () -> new RuntimeException(
                                "Order not found"
                        )
                );

        Payment payment =
                new Payment();

        payment.setCustomerOrder(
                order
        );

        payment.setAmount(
                order.getTotalAmount()
        );

        payment.setStatus(
                "PAID"
        );

        payment.setPaymentDate(
                LocalDateTime.now()
        );

        return paymentRepository.save(
                payment
        );
    }
    
    public java.util.List<Payment> getPaymentHistory(
            String userEmail
    ) {

        return paymentRepository
                .findByCustomerOrder_UserEmail(
                        userEmail
                );
    }

}