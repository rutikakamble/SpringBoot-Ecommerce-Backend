package com.rutika.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

import com.rutika.ecommerce.entity.CustomerOrder;

public interface CustomerOrderRepository
        extends JpaRepository<CustomerOrder, Integer> {
	
	List<CustomerOrder> findByUserEmail(
	        String userEmail
	);
	
	Optional<CustomerOrder> findById(Integer orderId);

}