package com.example.ordermanagement.controller;

import com.example.ordermanagement.dto.OrderRequestDTO;
import com.example.ordermanagement.dto.OrderResponseDTO;
import com.example.ordermanagement.entity.OrderStatus;
import com.example.ordermanagement.service.OrderService;
import com.example.ordermanagement.mapper.OrderMapper;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final OrderMapper orderMapper;

    public OrderController(OrderService orderService, OrderMapper orderMapper) {
        this.orderService = orderService;
        this.orderMapper = orderMapper;
    }

    @PostMapping
    public OrderResponseDTO createOrder(@Valid @RequestBody OrderRequestDTO orderRequest) {
        var order = orderMapper.toEntity(orderRequest);
        var saved = orderService.createOrder(order);
        return orderMapper.toDto(saved);
    }

    @GetMapping("/{id}")
    public OrderResponseDTO getOrderById(@PathVariable Long id) {
        return orderMapper.toDto(orderService.getOrderById(id));
    }

    @PutMapping("/{id}/status")
    public OrderResponseDTO updateOrderStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        return orderMapper.toDto(orderService.updateOrderStatus(id, status));
    }

    @GetMapping
    public List<OrderResponseDTO> listOrders(@RequestParam(required = false) OrderStatus status) {
        return orderService.listOrders(status).stream().map(orderMapper::toDto).toList();
    }

    @DeleteMapping("/{id}")
    public String cancelOrder(@PathVariable Long id) {
        return orderService.cancelOrder(id);
    }
}
