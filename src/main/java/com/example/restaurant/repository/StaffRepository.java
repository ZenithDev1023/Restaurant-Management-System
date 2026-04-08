package com.example.restaurant.repository;


import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.restaurant.model.entity.Shift;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.Table;
import com.example.restaurant.model.enums.Role;

public interface StaffRepository extends JpaRepository<Staff, Long> {

    Optional<Staff> findByName(String name);

    void deleteByName(String name);
    void deleteByRating(double rating);

    Staff updateStaff(Staff updatedStaff);

    boolean existsByName(String name);
    
    List<Staff> findByRole(Role role);
    List<Staff> findByRating(double rating);
    List<Staff> findByAssignedSectionAndTables(Shift assignedSection, List<Table> tables);
    List<Staff> findByTotalSales(double totalSales);
    
}
