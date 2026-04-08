package com.example.restaurant.model.entity;

import java.util.List;

import org.antlr.v4.runtime.misc.NotNull;

import com.example.restaurant.model.enums.PaymentMethod;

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
public class Payment {

    // Fields
    @Id
    @NotNull
    private Order order;

    @NotNull
    private double amount;

    @NotNull
    private PaymentMethod method;

    @NotNull
    private double tipAmount;

    @Column(name = "split_with", nullable = false)
    private List<Payment> splitWith;

    @NotNull
    private String receipt;


    public Payment(Order order, double amount, PaymentMethod method, double tipAmount, List<Payment> splitWith, String receipt) {
        this.order = order;
        this.amount = amount;
        this.method = method;
        this.tipAmount = tipAmount;
        this.splitWith = splitWith;
        this.receipt = receipt;
    }

    
    @Override
    public String toString() {
        return String.format(
            "order: %s, amount: %s, method: %s, tip_amount: %s, split_with: %s, receipt: %s",
            order, amount, method, tipAmount, splitWith, receipt
        );
    }
}
