package com.example.restaurant.dto.request;

import java.time.LocalDateTime;
import java.util.List;

import com.example.restaurant.model.entity.OrderItem;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.enums.OrderStatus;


import lombok.Data;


@Data
public class OrderRequestDTO {

    private Long id;

    private List<OrderItem> items;

    private Staff server;

    private OrderStatus status;

    private LocalDateTime createdAt;

    private String message;

}
