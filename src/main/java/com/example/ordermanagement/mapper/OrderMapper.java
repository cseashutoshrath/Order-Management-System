package com.example.ordermanagement.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import com.example.ordermanagement.dto.*;
import com.example.ordermanagement.entity.Order;
import com.example.ordermanagement.entity.OrderItem;
import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);

    @Mapping(target = "id", ignore = true)
    Order toEntity(com.example.ordermanagement.dto.OrderRequestDTO dto);

    OrderItem toEntity(com.example.ordermanagement.dto.OrderItemDTO dto);

    OrderResponseDTO toDto(Order order);

    List<OrderItemResponseDTO> itemsToItemDtos(List<OrderItem> items);
}
