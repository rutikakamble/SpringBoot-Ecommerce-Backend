package com.rutika.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.web.bind.annotation.*;

import com.rutika.ecommerce.service.OrderService;

import java.util.List;

import com.rutika.ecommerce.entity.CustomerOrder;
import com.rutika.ecommerce.enums.OrderStatus;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place")
    public String placeOrder(
            @RequestParam String userEmail
    ) {

        return orderService.placeOrder(
                userEmail
        );
    }
    
    @GetMapping("/history")
    public List<CustomerOrder> getOrderHistory(
            @RequestParam String userEmail
    ) {

        return orderService.getOrderHistory(
                userEmail
        );
    }
    
    @PutMapping("/status/{orderId}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateOrderStatus(
            @PathVariable Integer orderId,
            @RequestParam OrderStatus status
    ) {

        return orderService.updateOrderStatus(
                orderId,
                status
        );
    }
}