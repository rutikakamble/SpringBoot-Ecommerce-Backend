package com.rutika.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rutika.ecommerce.entity.Payment;
import com.rutika.ecommerce.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/pay")
    public Payment payOrder(

            @RequestParam Integer orderId

    ) {

        return paymentService.payOrder(
                orderId
        );
    }

    @GetMapping("/history")
    public List<Payment> getPaymentHistory(

            @RequestParam String userEmail

    ) {

        return paymentService.getPaymentHistory(
                userEmail
        );
    }
}