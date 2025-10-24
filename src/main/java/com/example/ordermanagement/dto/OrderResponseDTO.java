package com.example.ordermanagement.dto;

import com.example.ordermanagement.entity.OrderStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
@Data
public class OrderResponseDTO {
    private Long id;
    private String customerName;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private List<OrderItemResponseDTO> items;
}
