package com.example.restaurant.model.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.example.restaurant.model.enums.Role;


@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
    name = "staff",
    indexes = {
        @Index(name = "name_idx", columnList = "name"),
        @Index(name = "role_idx", columnList = "role"),
        @Index(name = "pin_idx", columnList = "pin_code"),
        @Index(name = "shift_idx", columnList = "current_shift"),
        @Index(name = "sales_idx", columnList = "total_sales"),
        @Index(name = "rating_idx", columnList = "rating")
    }
)
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Staff name is required")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Staff role is required")
    @Enumerated(EnumType.STRING)
    private Role role;

    @NotBlank(message = "Pin code is required")
    @Size(min = 000000, max = 999999, message = "Pin code must be between 0000000 and 999999")
    @Column(name = "pin_code", nullable = false)
    private String pinCode;

    @NotNull(message = "Current shift is required")
    @ManyToOne(optional = false)
    @JoinColumn(name = "current_shift_id")
    private Shift currentShift;

    @OneToMany(mappedBy = "currentServer")
    private List<TableEntity> tablesServed = new ArrayList<>();

    @Column(name = "total_sales")
    private double totalSales;

    @Min(value = 0)
    @Max(value = 10)
    @NotNull(message = "Rating must be between 0 and 10")
    @Column(nullable = false)
    private double rating;


    @Override
    public String toString() {
        return String.format(
            "name: %s, role: %s, pin_code: %s, current_shift: %s, tables_served: %s, total_sales: %.2f, rating: %.2f",
            name, role, pinCode, currentShift, tablesServed, totalSales, rating
        );
    }
    
}
