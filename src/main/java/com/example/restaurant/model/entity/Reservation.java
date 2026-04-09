package com.example.restaurant.model.entity;

import java.time.LocalDateTime;

import com.example.restaurant.model.entity.Table;
import com.example.restaurant.model.enums.ReservationStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "reservation")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @NotNull
    @Column(name = "phone", nullable = false)
    private String phone;

    @Column(name= "party_size", nullable = false)
    private int partySize;

    @Column(name = "date_time", nullable = false)
    private LocalDateTime dateTime;

    @ManyToOne
    @JoinColumn(name = "assigned_table_id", nullable = false)
    private Table assignedTable;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ReservationStatus status;

    @Column(name = "special_requests")
    private String specialRequests;
    

    @Override
    public String toString() {
        return String.format(
            "Reservation_ID: %d, customer_name: %s, phone: %s, party_size: %d, date_time: %s, assigned_table: %s, status: %s, special_requests: %s",
            customerName, phone, partySize, dateTime, assignedTable, status, specialRequests
        );
    }
}
