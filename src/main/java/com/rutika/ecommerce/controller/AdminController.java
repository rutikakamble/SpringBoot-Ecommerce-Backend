package com.rutika.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rutika.ecommerce.dto.AdminDashboardDTO;
import com.rutika.ecommerce.service.AdminService;

@RestController
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/admin/test")
    public String adminTest() {

        return "Welcome Admin";
    }
    
    @GetMapping("/admin/total-users")
    public Long getTotalUsers() {

        return adminService.getTotalUsers();
    }
    
    @GetMapping("/admin/total-products")
    public Long getTotalProducts() {

        return adminService.getTotalProducts();
    }
    
    @GetMapping("/admin/total-orders")
    public Long getTotalOrders() {

        return adminService.getTotalOrders();
    }
    
    @GetMapping("/admin/total-revenue")
    public Double getTotalRevenue() {

        return adminService.getTotalRevenue();
    }
    
    @GetMapping("/admin/total-reviews")
    public Long getTotalReviews() {

        return adminService.getTotalReviews();
    }

    @GetMapping("/admin/total-payments")
    public Long getTotalPayments() {

        return adminService.getTotalPayments();
    }
    
    @GetMapping("/admin/dashboard")
    public AdminDashboardDTO getDashboard() {

        return adminService.getDashboard();
    }
    
}