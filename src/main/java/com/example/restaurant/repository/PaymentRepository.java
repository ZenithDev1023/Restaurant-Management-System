package com.example.restaurant.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.entity.Payment;
import com.example.restaurant.model.enums.PaymentMethod;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    
    Optional<Payment> findByOrder(Order order);

    void deleteByOrder(Order order);
    void deleteByPaymentMethod(PaymentMethod method);
    void deleteByTipAmount(double tipAmount);

    List<Payment> findByAmount(double amount);
    List<Payment> findByPaymentMethod(PaymentMethod method);
    List<Payment> findByTipAmount(double tipAmount);
}
