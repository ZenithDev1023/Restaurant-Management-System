package com.example.restaurant.model.entity;

import com.example.restaurant.model.enums.TableStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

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
    name = "restaurant_table",
    indexes = {
        @Index(name = "table_idx", columnList = "table_number"),
        @Index(name = "capacity_idx", columnList = "capacity"),
        @Index(name = "status_idx", columnList = "status"),
        @Index(name = "order_idx", columnList = "current_order"),
        @Index(name = "server_idx", columnList = "current_server"),
        @Index(name = "x_idx", columnList = "x_position"),
        @Index(name = "y_idx", columnList = "y_position")
    }
)
public class TableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(value = 1, message = "Table number must be atleast 1")
    @Max(value = 9999, message = "Table number cannot exceed 9999")
    @Column(name = "table_number", nullable = false, unique = true)
    private int tableNumber;

    @Min(value = 1, message = "Smallest table capacity is 1")
    @Max(value = 12, message = "Largest table capacity is 12")
    @NotNull(message = "Capacity is required")
    private int capacity;

    @Enumerated(EnumType.STRING)
    @Column(name = "table_status", nullable = false)
    private TableStatus status;

    @NotNull(message = "Current order is required")
    @OneToOne(optional = false)
    @JoinColumn(name = "current_order_id")
    private Order currentOrder;

    @NotNull(message = "Current server is required")
    @ManyToOne(optional = false)
    @JoinColumn(name = "current_server_id")
    private Staff currentServer;

    @NotNull(message = "X postioning of table is required")
    @Column(name = "x_position", nullable = false)
    private int xPosition;

    @NotNull(message = "Y positioning of table is required")
    @Column(name = "y_position", nullable = false)
    private int yPosition;


    public TableEntity(int tableNumber, int capacity, TableStatus status, Order currentOrder, Staff currentServer, int xPosition, int yPosition) {
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        this.status = status;
        this.currentOrder = currentOrder;
        this.currentServer = currentServer;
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
