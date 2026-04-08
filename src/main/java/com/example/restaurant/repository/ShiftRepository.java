package com.example.restaurant.repository;

import java.util.Optional;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.restaurant.model.entity.Shift;
import com.example.restaurant.model.entity.Table;

@Repository
public interface ShiftRepository extends JpaRepository<Shift, Long> {

    Optional<Shift> findById(int id);

    void deleteById(int id);
    void deleteByOrdersProcessed(int ordersProcessed);
    void deleteByTotalSales(double totalSales);

    boolean existsById(int id);
    boolean hasShiftsLeft(String name);

    List<Shift> findByStartTime(LocalDateTime startTime);
    List<Shift> findByEndTime(LocalDateTime endTime);
    List<Shift> findByStartAndEndTime(LocalDateTime startTime, LocalDateTime endTime);
    Shift findByAssignedSection(List<Table> assignedSection);


}
