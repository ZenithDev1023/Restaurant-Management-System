package com.example.restaurant.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.restaurant.model.entity.Shift;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.Table;
import com.example.restaurant.model.enums.Role;
import com.example.restaurant.repository.ShiftRepository;
import com.example.restaurant.repository.StaffRepository;


@Service
public class StaffService {

    private StaffRepository staffRepository;
    private ShiftRepository shiftRepository;

    @Autowired
    public StaffService(StaffRepository staffRepository, ShiftRepository shiftRepository) {
        this.staffRepository = staffRepository;
        this.shiftRepository = shiftRepository;
    }


    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('MANAGER')")
    public Optional<Staff> getByName(String name) {
        return staffRepository.findByName(name);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('MANAGER')")
    public List<Staff> getByRole(Role role) {
        return staffRepository.findByRole(role);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('MANAGER')")
    public List<Staff> getByRating(double rating) {
        return staffRepository.findByRating(rating);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('MANAGER')")
    public List<Staff> getByTablesServed(List<Table> tables) {
        Shift assignedSection = shiftRepository.findByAssignedSection(tables);

        return staffRepository.findByAssignedSectionAndTables(assignedSection, tables);
    }

    @Transactional(readOnly = true) 
    @PreAuthorize("hasRole('MANAGER')")
    public List<Staff> getBtTotalSales(double totalSales) {
        return staffRepository.findByTotalSales(totalSales);
    }


    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public Staff updateStaff(Staff updatedStaff) {
        Staff staff = staffRepository
            .findByName(updatedStaff.getName())
            .orElseThrow(() -> new RuntimeException("Staff not found"));

        staff.setName(updatedStaff.getName());
        staff.setRole(updatedStaff.getRole());
        staff.setPinCode(updatedStaff.getPinCode());
        staff.setCurrentShift(updatedStaff.getCurrentShift());
        staff.setTablesServed(updatedStaff.getTablesServed());
        staff.setTotalSales(updatedStaff.getTotalSales());
        staff.setRating(updatedStaff.getRating());

        return staff;
    }


    @Transactional
    @PreAuthorize("hasRole('MANAGER')")
    public boolean existsByName(String name) {
        return staffRepository.existsByName(name);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByName(String name) {

        boolean shifts = shiftRepository.hasShiftsLeft(name);
        if (shifts) {
            throw new RuntimeException("Cannot delete a Worker who has shifts left");
        }

        staffRepository.deleteByName(name);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByRating(double rating) {
        staffRepository.deleteByRating(rating);
    }
}
