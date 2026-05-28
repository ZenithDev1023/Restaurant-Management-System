package com.example.restaurant.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.enums.Role;

public interface StaffRepository extends JpaRepository<Staff, Long> {

    Optional<Staff> findByName(String name);
    List<Staff> findByRole(Role role);
    boolean existsByName(String name);
    void deleteByName(String name);

    List<Staff> findByRating(double rating);
    List<Staff> findByTotalSales(double totalSales);
    void deleteByRating(double rating);
    
}
