package com.rutika.ecommerce.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer paymentId;

    @ManyToOne
    private CustomerOrder customerOrder;

    private Double amount;

    private String status;

    private LocalDateTime paymentDate;

    public Integer getPaymentId() {

        return paymentId;
    }

    public void setPaymentId(
            Integer paymentId
    ) {

        this.paymentId = paymentId;
    }

    public CustomerOrder getCustomerOrder() {

        return customerOrder;
    }

    public void setCustomerOrder(
            CustomerOrder customerOrder
    ) {

        this.customerOrder = customerOrder;
    }

    public Double getAmount() {

        return amount;
    }

    public void setAmount(
            Double amount
    ) {

        this.amount = amount;
    }

    public String getStatus() {

        return status;
    }

    public void setStatus(
            String status
    ) {

        this.status = status;
    }

    public LocalDateTime getPaymentDate() {

        return paymentDate;
    }

    public void setPaymentDate(
            LocalDateTime paymentDate
    ) {

        this.paymentDate = paymentDate;
    }
}