package com.example.restaurant.model.enums;

import lombok.Getter;

@Getter
public enum PaymentMethod {
    CARD("Card"),
    CASH("Cash"),
    PAYPAL ("Paypal"),
    CHEQUE("Cheque");

    private String name;

    PaymentMethod(String name) {
        this.name = name;
    }
    
}
