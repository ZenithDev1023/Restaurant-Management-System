package com.example.restaurant.dto.response;

import java.util.List;

import com.example.restaurant.model.entity.OrderItem;
import com.example.restaurant.model.enums.OrderStatus;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Builder
@Setter
@Getter
public class OrderResponseDTO {

    private Long id;

    private List<OrderItem> items;

    private OrderStatus status;

    private String message;
    
}
