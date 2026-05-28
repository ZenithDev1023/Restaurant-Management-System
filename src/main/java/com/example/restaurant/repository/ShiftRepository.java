package com.example.restaurant.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.restaurant.model.entity.Shift;
import com.example.restaurant.model.entity.Staff;


@Repository
public interface ShiftRepository extends JpaRepository<Shift, Long> {

    Optional<Shift> findByStaff(Staff staff);

    boolean existsByStaff(Staff staff);

    void deleteByStaff(Staff staff);

}
