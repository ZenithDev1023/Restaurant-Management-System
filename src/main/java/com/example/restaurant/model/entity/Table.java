package com.example.restaurant.model.entity;

import java.time.LocalDateTime;

import com.example.restaurant.model.enums.TableStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "restaurant_table")
public class Table {

    // Fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "table_number", nullable = false, unique = true)
    private Integer tableNumber;

    @NotNull
    private Integer capacity;

    @Enumerated(EnumType.STRING)
    @Column(name = "table_status", nullable = false)
    private TableStatus status;

    @OneToOne
    @JoinColumn(name = "current_order_id", nullable = false)
    private Order currentOrder;

    @ManyToOne
    @JoinColumn(name = "current_server_id", nullable = false)
    private Staff currentServer;

    @Column(name = "x_position", nullable = false)
    private Integer xPosition;

    @Column(name = "y_position", nullable = false)
    private Integer yPosition;


    @Override
    public String toString() {
        return String.format(
            "table_number: %d, Capacity: %d, table_status: %s, current_order %s, current_server: %s, x_position: %d, y_position: %d",
            tableNumber, capacity, status, currentOrder, currentServer, xPosition, yPosition

        );
    }
    
}
