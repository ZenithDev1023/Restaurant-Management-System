package com.example.restaurant.model.entity;

import java.util.ArrayList;
import java.util.List;

import com.example.restaurant.model.enums.Role;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(name = "pin_code", nullable = false)
    private String pinCode;

    @ManyToOne
    @JoinColumn(name = "current_shift_id", nullable = false)
    private Shift currentShift;

    @OneToMany(mappedBy = "currentServer")
    private List<Table> tablesServed = new ArrayList<>();

    @Column(name = "total_sales")
    private double totalSales;

    @NotNull
    private double rating;


    @Override
    public String toString() {
        return String.format(
            "name: %s, role: %s, pin_code: %s, current_shift: %s, tables_served: %s, total_sales: %.2f, rating: %.2f",
            name, role, pinCode, currentShift, tablesServed, totalSales, rating
        );
    }
    
}
