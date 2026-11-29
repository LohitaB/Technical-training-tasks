package com.example.flowerdelivery.service;

import com.example.flowerdelivery.model.CustomerOrder;
import com.example.flowerdelivery.model.Flower;
import com.example.flowerdelivery.repository.CustomerOrderRepository;
import com.example.flowerdelivery.repository.FlowerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class OrderService {
    private final CustomerOrderRepository orders;
    private final FlowerRepository flowers;

    public OrderService(CustomerOrderRepository orders, FlowerRepository flowers) {
        this.orders = orders;
        this.flowers = flowers;
    }

    @Transactional
    public CustomerOrder placeOrder(String username, String customerName, String phone,
                                    String address, Map<Long, Integer> cart) {
        if (cart == null || cart.isEmpty()) throw new IllegalArgumentException("Your cart is empty.");
        BigDecimal total = BigDecimal.ZERO;
        StringBuilder summary = new StringBuilder();

        for (var entry : cart.entrySet()) {
            Flower flower = flowers.findById(entry.getKey())
                    .orElseThrow(() -> new IllegalArgumentException("A selected flower is no longer available."));
            int quantity = entry.getValue();
            if (quantity < 1 || quantity > flower.getStock()) {
                throw new IllegalArgumentException("Insufficient stock for " + flower.getName());
            }
            total = total.add(flower.getPrice().multiply(BigDecimal.valueOf(quantity)));
            summary.append(flower.getName()).append(" x ").append(quantity).append("; ");
            flower.setStock(flower.getStock() - quantity);
        }

        return orders.save(new CustomerOrder(username, customerName, phone, address, total, summary.toString()));
    }
}
