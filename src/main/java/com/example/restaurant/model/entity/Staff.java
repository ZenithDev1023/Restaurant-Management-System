package com.example.restaurant.model.entity;

import java.security.interfaces.DSAPrivateKey;
import java.util.List;

import org.antlr.v4.runtime.misc.NotNull;

import com.example.restaurant.model.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Staff {

    // Fields
    @Id
    private String name;

    @NotNull
    private Role role;

    @Column(name = "pin_code", nullable = false)
    private String pinCode;

    @Column(name = "current_shift", nullable = false)
    private Shift currentShift;

    @Column(name = "tables_served", nullable = false)
    private List<Table> tablesServed;

    @Column(name = "total_sales", nullable = false)
    private double totalSales;

    @NotNull
    private double rating;



    public Staff(String name, Role role, String pinCode, Shift currentShift, List<Table> tablesServed, double totalSales, double rating) {
        this.name = name;
        this.role = role;
        this.pinCode = pinCode;
        this.currentShift = currentShift;
        this.tablesServed = tablesServed;
        this.totalSales = totalSales;
        this.rating = rating;
    }


    @Override
    public String toString() {
        return String.format(
            "name: %s, role: %s, pin_code: %s, current_shift: %s, tables_served: %s, total_sales: %.2f, rating: %.2f",
            name, role, pinCode, currentShift, tablesServed, totalSales, rating
        );
    }
    
}
