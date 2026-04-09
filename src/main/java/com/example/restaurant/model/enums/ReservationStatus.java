package com.example.restaurant.model.enums;

import lombok.Getter;

@Getter
public enum ReservationStatus {
    CONFIRMED("Confirmed"),
    SEATED("Seated"),
    CANCELLED("Cancelled"),
    NO_SHOW("No_Show");

    private String status;

    ReservationStatus(String status) {
        this.status = status;
    }
}
