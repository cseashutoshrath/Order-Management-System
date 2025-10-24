package com.example.ordermanagement.dto;

import lombok.Data;

@Data
public class OrderItemResponseDTO {
    private String productName;
    private Integer quantity;
}
