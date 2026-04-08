package com.example.restaurant.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.restaurant.model.entity.Reservation;
import com.example.restaurant.model.entity.Table;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    Optional<Reservation> findByCustomerName(String customerName);

    void deleteByCustomerName(String customerName);
    void deleteByAssignedTable(Table assignedTable);

    boolean existsByTime(Table t, LocalDateTime start, LocalDateTime end);
    boolean existsByTableNumber(int tableNumber, LocalDateTime time);
    boolean existsByCustomerName(String customerName);
    boolean existsByAssignedTable(Table assignedTable);

    Table findByTableAndDatetime(Table table, LocalDateTime time);
    List<Reservation> findByPhone(String phone);
    List<Reservation> findByPartySize(int partySize);
    List<Reservation> findByAssignedTable(Table assignedTable);
    List<Reservation> findBySpecialRequests(String specialRequests);
}
