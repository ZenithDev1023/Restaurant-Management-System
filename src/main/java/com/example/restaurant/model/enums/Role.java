package com.example.restaurant.model.enums;

import lombok.Getter;

@Getter
public enum Role {
    WORKER("Worker"),
    MANAGER("Manager"),
    ADMIN("Admin");

    private String name;

    Role(String name) {
        this.name = name;
    }
    
}
