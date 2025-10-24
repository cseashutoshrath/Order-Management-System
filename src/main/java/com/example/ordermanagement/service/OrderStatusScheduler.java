package com.example.ordermanagement.service;

import com.example.ordermanagement.entity.Order;
import com.example.ordermanagement.entity.OrderStatus;
import com.example.ordermanagement.repository.OrderRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class OrderStatusScheduler {

    private final OrderRepository orderRepo;

    public OrderStatusScheduler(OrderRepository orderRepo) {
        this.orderRepo = orderRepo;
    }

    // Every 5 minutes
    @Scheduled(fixedRate = 300000)
    public void updatePendingOrders() {
        List<Order> pendingOrders = orderRepo.findByStatus(OrderStatus.PENDING);
        for (Order order : pendingOrders) {
            order.setStatus(OrderStatus.PROCESSING);
        }
        orderRepo.saveAll(pendingOrders);
    }
}
