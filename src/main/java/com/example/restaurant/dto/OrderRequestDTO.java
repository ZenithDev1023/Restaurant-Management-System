package com.example.restaurant.dto;

import com.example.restaurant.model.entity.Table;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.enums.OrderStatus;


import org.antlr.v4.runtime.misc.NotNull;

import jakarta.persistence.Id;
import lombok.Data;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@Builder
public class OrderRequestDTO {

    @Id
    @NotNull
    private String orderId;

    @NotNull
    private Table table;

    @NotNull
    private Staff server;

    @NotNull
    private OrderStatus status;

    
}
