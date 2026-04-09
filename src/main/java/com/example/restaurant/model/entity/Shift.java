package com.example.restaurant.model.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.restaurant.model.entity.Staff;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "shift")
public class Shift {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "staff_id", nullable = false)
    private Staff staff;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    @ManyToMany
    @JoinTable(
        name = "shift_tables",
        joinColumns = @JoinColumn(name = "shift_id"),
        inverseJoinColumns = @JoinColumn(name = "table_id")
    )
    private List<Table> assignedSection = new ArrayList<>();

    @Column(name = "orders_processed")
    private int ordersProcessed;

    @Column(name = "total_sales")
    private double totalSales;


    @Override
    public String toString() {
        return String.format(
            "staff: %s, start_time: %s, end_time: %s, assigned_sections: %s, orders_processed: %d, total_sales: %.2f",
            staff, startTime, endTime, assignedSection, ordersProcessed, totalSales
        );
    }
    
}
