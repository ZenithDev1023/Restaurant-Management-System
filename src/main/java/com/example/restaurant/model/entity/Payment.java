package com.example.restaurant.model.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.restaurant.model.enums.PaymentMethod;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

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
    name = "payments",
    indexes = {
        @Index(name = "order_idx", columnList = "order_id"),
        @Index(name = "transaction_complete_idx", columnList = "transaction_completed"),
        @Index(name = "transaction_time_idx", columnList = "transaction_time"),
        @Index(name = "amount_idx", columnList = "amount"),
        @Index(name = "payment_method_idx", columnList = "payment_method"),
        @Index(name = "tip_idx", columnList = "tip_amount"),
        @Index(name = "receipt_idx", columnList = "receipt")
    }

)
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "order_id")
    private Order order;

    @Column(name = "transaction_completed")
    private boolean transactionCompleted;

    @Column(name = "transaction_time")
    private LocalDateTime transactionTime;

    @Min(value = 20, message = "Minimum transaction amount is £20")
    @Max(value = 9999, message = "Maximum transaction amount is £9999")
    @Column(nullable = false)
    private double amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", nullable = false)
    private PaymentMethod method;

    @Min(value = 2, message = "Minimum transaction amount is 10%")
    @Max(value = 9999, message = "Maximum transaction amount is 100% of £9999")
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


    public boolean isTransactionComplete() {
        return transactionCompleted;
    }


    public void markTransactionCompletedAndTime(Payment payment) {
        payment.setTransactionTime(LocalDateTime.now());
        payment.setTransactionCompleted(true);
    }

    
    @Override
    public String toString() {
        return String.format(
            "order: %s, amount: %s, method: %s, tip_amount: %s, split_with: %s, receipt: %s",
            order, amount, method, tipAmount, splitWith, receipt
        );
    }
}
