package com.example.restaurant.model.entity;

import java.time.LocalDateTime;

import com.example.restaurant.model.enums.ReservationStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
    name = "reservations",
    indexes = {
        @Index(name = "name_idx", columnList = "customer_name"),
        @Index(name = "phone_idx", columnList = "phone"),
        @Index(name = "size_idx", columnList = "party_size"),
        @Index(name = "time_idx", columnList = "date_time"),
        @Index(name = "table_idx", columnList = "assigned_table"),
        @Index(name = "status_idx", columnList = "status"),
        @Index(name = "requests_idx", columnList = "special_requests"),
        @Index(name = "creation_idx", columnList = "created_at"),
        @Index(name = "updated_idx", columnList = "updated_at")
    }
)
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Customer name is required")
    @Size(min = 1, max = 100, message = "Customer name must be between 1 and 100 characters")
    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @NotNull(message = "Phone number is required")
    @Size(min = 1, max = 20, message = "Phone number must be between 1 and 20 characters")
    @Column(name = "phone", nullable = false)
    private String phone;

    @Min(value = 1, message = "Minimum party size is 1")
    @Max(value = 12, message = "Maximum party size is 12")
    @Column(name= "party_size", nullable = false)
    private int partySize;

    @NotNull(message = "Date time is required")
    @Column(name = "date_time", nullable = false)
    private LocalDateTime dateTime;

    @ManyToOne(optional = false)
    @JoinColumn(name = "assigned_table_id")
    private TableEntity assignedTable;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ReservationStatus status;

    @Column(name = "special_requests")
    private String specialRequests;

    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;


    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    


    @Override
    public String toString() {
        return String.format(
            "Reservation_ID: %d, customer_name: %s, phone: %s, party_size: %d, date_time: %s, assigned_table: %s, status: %s, special_requests: %s",
            customerName, phone, partySize, dateTime, assignedTable, status, specialRequests
        );
    }
}
