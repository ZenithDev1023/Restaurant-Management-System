package com.example.restaurant.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.restaurant.model.entity.Reservation;


@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    Optional<Reservation> findByCustomerName(String customerName);

    boolean existsByCustomerName(String customerName);

    void deleteByCustomerName(String customerName);
}
