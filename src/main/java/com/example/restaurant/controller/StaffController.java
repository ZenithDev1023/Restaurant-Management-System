package com.example.restaurant.controller;

import com.example.restaurant.model.entity.Shift;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.Table;
import com.example.restaurant.model.enums.Role;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;
import java.util.List;

import com.example.restaurant.service.StaffService;

@Controller
public class StaffController {

    private StaffService staffService;

    @Autowired
    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }


    public Optional<Staff> getStaff(
        @RequestParam(required = true) String name,
        @RequestParam(required = true) Role role,
        @RequestParam(required = true) String pinCode,
        @RequestParam(required = true) Shift currentShift,
        @RequestParam(required = true) List<Table> tablesServed,
        @RequestParam(required = true) double totalSales,
        @RequestParam(required = true) double rating
    ) {
        if (name != null) {
            return staffService.getByName(name);
        } else if (role != null) {
            return staffService.getByRole(role);
        } else if (pinCode != null) {
            return staffService.getByPinCode(pinCode);
        } else if (currentShift != null) {
            return staffService.getByCurrentShift(currentShift);
        } else if (tablesServed != null) {
            return staffService.getByTablesServed(tablesServed);
        } else if (totalSales >= 0.0) {
            return staffService.getByTotalSales(totalSales);
        } else {
            return staffService.getByRating(rating);
        }
    }
}
