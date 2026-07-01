package com.rutika.ecommerce.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rutika.ecommerce.dto.AdminDashboardDTO;
import com.rutika.ecommerce.entity.CustomerOrder;
import com.rutika.ecommerce.repository.CustomerOrderRepository;
import com.rutika.ecommerce.repository.PaymentRepository;
import com.rutika.ecommerce.repository.ProductRepository;
import com.rutika.ecommerce.repository.ReviewRepository;
import com.rutika.ecommerce.repository.UserRepository;


@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomerOrderRepository customerOrderRepository;
    
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private PaymentRepository paymentRepository;
    
    public Long getTotalUsers() {

        return userRepository.count();
    }
    
    public Long getTotalProducts() {

        return productRepository.count();
    }
    
    public Long getTotalOrders() {

        return customerOrderRepository.count();
    }
    
    public Double getTotalRevenue() {

        Double totalRevenue = 0.0;

        List<CustomerOrder> orders =
                customerOrderRepository.findAll();

        for (CustomerOrder order : orders) {

            totalRevenue +=
                    order.getTotalAmount();
        }

        return totalRevenue;
    }
    
    public Long getTotalReviews() {

        return reviewRepository.count();
    }

    public Long getTotalPayments() {

        return paymentRepository.count();
    }
    
    public AdminDashboardDTO getDashboard() {

        AdminDashboardDTO dashboard =
                new AdminDashboardDTO();

        dashboard.setTotalUsers(
                userRepository.count());

        dashboard.setTotalProducts(
                productRepository.count());

        dashboard.setTotalOrders(
                customerOrderRepository.count());

        dashboard.setTotalRevenue(
                getTotalRevenue());

        dashboard.setTotalReviews(
                reviewRepository.count());

        dashboard.setTotalPayments(
                paymentRepository.count());

        return dashboard;
    }
    
}