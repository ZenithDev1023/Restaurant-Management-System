package com.example.restaurant.model.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import com.example.restaurant.model.entity.Table;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.enums.OrderStatus;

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
@Table(name = "order")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false, unique = true)
    private String orderNumber;

    @ManyToOne
    @JoinColumn(name = "table_id", nullable = false)
    private Table table;

    @ManyToOne
    @JoinColumn(name = "server_id", nullable = false)
    private Staff server;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> items = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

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


    @Override
    public String toString() {
        return String.format(
            "order_Number: %s, Table: %s, Server: %s, items: %s, status: %s, created_at: %s, ready_at: %s, served_at: %s, modifiers: %s",
            orderNumber, table, server, items, status, createdAt, readyAt, servedAt, modifiers
        );
    }
    
}
