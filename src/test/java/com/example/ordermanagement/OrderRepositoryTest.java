package com.example.ordermanagement;

import com.example.ordermanagement.entity.Order;
import com.example.ordermanagement.entity.OrderStatus;
import com.example.ordermanagement.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

    @Test
    void testFindByStatus() {
        Order o1 = new Order();
        o1.setCustomerName("A");
        o1.setStatus(OrderStatus.PENDING);
        orderRepository.save(o1);

        List<Order> pending = orderRepository.findByStatus(OrderStatus.PENDING);
        assertFalse(pending.isEmpty());
    }
}
