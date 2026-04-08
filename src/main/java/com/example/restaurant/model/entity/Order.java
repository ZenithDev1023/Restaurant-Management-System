package com.example.restaurant.model.entity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.antlr.v4.runtime.misc.NotNull;

import com.example.restaurant.model.enums.OrderStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
public class Order {

    // Fields
    @Id
    @Column(name = "order_id", nullable = false)
    private String orderId;

    @NotNull
    private Table table;

    @NotNull
    private Staff server;

    @NotNull
    private List<Order> items;

    @NotNull
    private OrderStatus status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "ready_at", nullable = false)
    private LocalDateTime readyAt;

    @Column(name = "served_at", nullable = false)
    private LocalDateTime servedAt;

    @NotNull
    private Map<String, String> modifiers;


    public Order(String orderId, Table table, Staff server, List<Order> items, OrderStatus status, LocalDateTime createdAt, LocalDateTime readyAt, LocalDateTime servedAt, Map<String, String> modifiers) {
        this.orderId = orderId;
        this.table = table;
        this.server = server;
        this.items = items;
        this.status = status;
        this.createdAt = createdAt;
        this.readyAt = readyAt;
        this.servedAt = servedAt;
        this.modifiers = modifiers;
    }
    


    @Override
    public String toString() {
        return String.format(
            "order_id: %s, Table: %s, Server: %s, items: %s, status: %s, created_at: %s, ready_at: %s, served_at: %s, modifiers: %s",
            orderId, table, server, items, status, createdAt, readyAt, servedAt, modifiers
        );
    }
    
}
