package com.example.restaurant.model.entity;

import java.util.ArrayList;
import java.util.List;

import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.enums.PaymentMethod;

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
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(nullable = false)
    private double amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod method;

    @Column(name = "tip_amount")
    private double tipAmount;


    @ManyToMany
    @JoinTable(
        name = "payment_splits",
        joinColumns = @JoinColumn(name = "payment_id"),
        inverseJoinColumns = @JoinColumn(name = "split_payment_id")
    )
    private List<Payment> splitWith = new ArrayList<>();

    @Column(columnDefinition = "TEXT")
    private String receipt;

    
    @Override
    public String toString() {
        return String.format(
            "order: %s, amount: %s, method: %s, tip_amount: %s, split_with: %s, receipt: %s",
            order, amount, method, tipAmount, splitWith, receipt
        );
    }
}
