package com.example.restaurant.model.enums;

import lombok.Getter;

@Getter
public enum Role {
    USER("User"),
    ADMIN("Admin"),
    PM("Pm"),
    MANAGER("Manager"),
    STAFF("Staff");

    private String type;

    Role(String type) {
        this.type = type;
    }
}
