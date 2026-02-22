package com.fullstack.mapper;

import com.fullstack.model.OrderItem;
import com.fullstack.payload.dto.OrderItemDto;

public class OrderItemMapper {

    public static OrderItemDto toDto(OrderItem item) {

        if(item == null) return null;
        return OrderItemDto.builder()
                .id(item.getId())
                .productId(item.getId())
                .quantity(item.getQuantity())
                .price(item.getPrice())
                .product(ProductMapper.toDto(item.getProduct()))
                .build();
    }
}
