package com.rutika.ecommerce.service;

import java.time.LocalDateTime;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rutika.ecommerce.entity.Cart;
import com.rutika.ecommerce.entity.CartItem;
import com.rutika.ecommerce.entity.CustomerOrder;
import com.rutika.ecommerce.entity.OrderItem;
import com.rutika.ecommerce.repository.CartItemRepository;
import com.rutika.ecommerce.repository.CartRepository;
import com.rutika.ecommerce.repository.CustomerOrderRepository;
import com.rutika.ecommerce.repository.OrderItemRepository;
import com.rutika.ecommerce.enums.OrderStatus;

@Service
public class OrderService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private CustomerOrderRepository customerOrderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private EmailService emailService;

    @Transactional
    public String placeOrder(String userEmail) {

        Cart cart = cartRepository.findByUserEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        List<CartItem> cartItems =
                cartItemRepository.findByCart_Id(cart.getId());

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        CustomerOrder order = new CustomerOrder();
        order.setUserEmail(userEmail);
        order.setStatus(OrderStatus.PLACED);
        order.setOrderDate(LocalDateTime.now());

        double totalAmount = 0;

        for (CartItem item : cartItems) {
            totalAmount += item.getProduct().getPrice() * item.getQuantity();
        }

        order.setTotalAmount(totalAmount);

        customerOrderRepository.save(order);

        for (CartItem item : cartItems) {

            OrderItem orderItem = new OrderItem();
            orderItem.setCustomerOrder(order);
            orderItem.setProduct(item.getProduct());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(item.getProduct().getPrice());

            orderItemRepository.save(orderItem);
        }

        cartItemRepository.deleteByCart_Id(cart.getId());
        
        String emailBody =
                "<h2>🎉 Order Confirmed Successfully</h2>"
              + "<p>Thank you for shopping with us!</p>"
              + "<hr>"
              + "<p><b>Order ID:</b> " + order.getOrderId() + "</p>"
              + "<p><b>Total Amount:</b> ₹" + totalAmount + "</p>"
              + "<p>Status: PLACED</p>"
              + "<br>"
              + "<p>We will notify you when your order is shipped 🚚</p>";


        // ✅ FINAL EMAIL (YOUR REQUIREMENT)
        emailService.sendEmail(
                "rutika839@gmail.com",
                "Order Confirmation - Ecommerce Store",
                emailBody
        );

        return "Order created successfully";
    }

    public List<CustomerOrder> getOrderHistory(String userEmail) {
        return customerOrderRepository.findByUserEmail(userEmail);
    }
    
    public String updateOrderStatus(
            Integer orderId,
            OrderStatus status
    ) {

        CustomerOrder order = customerOrderRepository
                .findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        order.setStatus(status);

        customerOrderRepository.save(order);

        return "Order status updated to " + status;
    }
}