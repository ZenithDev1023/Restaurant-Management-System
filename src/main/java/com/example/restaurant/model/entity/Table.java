package com.example.restaurant.model.entity;

import java.time.LocalDateTime;

import org.antlr.v4.runtime.misc.NotNull;

import com.example.restaurant.model.enums.TableStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Table {

    // Fields
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "table_number", nullable = false)
    private int tableNumber;

    @NotNull
    private Integer capacity;

    @Column(name = "table_status")
    private TableStatus status;


    @Column(name = "current_order", nullable = false)
    private Order currentOrder;

    @Column(name = "current_server", nullable = false)
    private Staff currentServer;

    @Column(name = "x_position", nullable = false)
    private Integer xPosition;

    @Column(name = "y_position", nullable = false)
    private Integer yPosition;


    public Table(int tableNumber, Integer capacity, TableStatus status, Order currentOrder, Staff currentServer, int xPosition, int yPosition) {
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        this.status = status;
        this.currentOrder = currentOrder;
        this.xPosition = xPosition;
        this.yPosition = yPosition;
    }


    @Override
    public String toString() {
        return String.format(
            "table_number: %d, Capacity: %d, table_status: %s, current_order %s, current_server: %s, x_position: %d, y_position: %d",
            tableNumber, capacity, status, currentOrder, currentServer, xPosition, yPosition

        );
    }
    
}
