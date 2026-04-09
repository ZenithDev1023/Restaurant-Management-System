package com.example.restaurant.model.enums;

import lombok.Getter;
import lombok.Setter;

@Getter
public enum TableStatus {
    AVAILABLE("Available"),
    OCCUPIED("Occupied");

    private String name;

    TableStatus(String name) {
        this.name = name;
    }

    
}
