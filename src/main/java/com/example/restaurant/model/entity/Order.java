package com.example.restaurant.model.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import com.example.restaurant.model.enums.OrderStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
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
    name = "orders",
    indexes = {
        @Index(name = "order_idx", columnList = "order_number"),
        @Index(name = "table_idx", columnList = "table_id"),
        @Index(name = "server_idx", columnList = "server_id"),
        @Index(name = "status_idx", columnList = "status"),
        @Index(name = "creation_time_idx", columnList = "created_at"),
        @Index(name = "ready_time_idx", columnList = "ready_at"),
        @Index(name = "served_time_idx", columnList = "served_at")
    }
)
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Order number is required")
    @Column(name = "order_id", nullable = false, unique = true)
    private String orderNumber;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    @ManyToOne(optional = false)
    @JoinColumn(name = "table_id")
    private TableEntity table;

    @ManyToOne(optional = false)
    @JoinColumn(name = "server_id")
    private Staff server;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @NotNull(message = "Created at is required")
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "ready_at")
    private LocalDateTime readyAt;

    @Column(name = "served_at")
    private LocalDateTime servedAt;

    @ElementCollection
    @CollectionTable(name = "order_modifiers", joinColumns = @JoinColumn(name = "order_id"))
    @MapKeyColumn(name = "modifier_key")
    @Column(name = "modifier_value")
    private Map<String, String> modifiers = new HashMap<>();     


    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public void markAsReady(Order order) {
        order.setReadyAt(LocalDateTime.now());
    }

    public void markAsServed(Order order) {
        order.setServedAt(LocalDateTime.now());
    }


    @Override
    public String toString() {
        return String.format(
            "order_number: %s, items: %s, Table: %s, Server: %s, status: %s, created_at: %s, ready_at: %s, served_at: %s, modifiers: %s",
            orderNumber, items, table, server, status, createdAt, readyAt, servedAt, modifiers
        );
    }
    
}
