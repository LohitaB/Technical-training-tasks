package com.example.flowerdelivery.repository;

import com.example.flowerdelivery.model.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {
    List<CustomerOrder> findByCustomerUsernameOrderByCreatedAtDesc(String customerUsername);
}
