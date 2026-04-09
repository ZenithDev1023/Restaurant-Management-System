package com.example.restaurant.model.enums;

import lombok.Getter;

@Getter
public enum OrderStatus {
    ORDERED("Ordered"),
    NOT_ORDERED("Not_ordered"),
    PREPARING("Preparing"),
    READY("Ready");

    private String name;

    OrderStatus(String name) {
        this.name = name;
    }
}
