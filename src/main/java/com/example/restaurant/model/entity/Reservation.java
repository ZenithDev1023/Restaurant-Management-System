package com.example.restaurant.model.entity;

import java.time.LocalDateTime;

import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.annotations.Collate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Reservation {

    // Fields
    @Id
    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @NotNull
    private String phone;

    @Column(name= "party_size", nullable = false)
    private int partySize;

    @Column(name = "date_time", nullable = false)
    private LocalDateTime dateTime;

    @Column(name = "assigned_table", nullable = false)
    private Table assignedTable;

    @NotNull
    private String status;

    @Column(name = "special_requests", nullable = false)
    private String specialRequests;


    public Reservation(String customerName, String phone, int partySize, LocalDateTime dateTime, Table assignedTable, String status, String specialRequests) {
        this.customerName = customerName;
        this.phone = phone;
        this.partySize = partySize;
        this.dateTime = dateTime;
        this.assignedTable = assignedTable;
        this.status = status;
        this.specialRequests = specialRequests;
    }
    

    @Override
    public String toString() {
        return String.format(
            "customer_name: %s, phone: %s, party_size: %d, date_time: %s, assigned_table: %s, status: %s, special_requests: %s",
            customerName, phone, partySize, dateTime, assignedTable, status, specialRequests
        );
    }
}
