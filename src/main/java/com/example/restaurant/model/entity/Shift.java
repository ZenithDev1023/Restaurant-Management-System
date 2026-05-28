package com.example.restaurant.model.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
    name = "shift", 
    indexes = {
        @Index(name = "staff_idx", columnList = "staff_id"),
        @Index(name = "start_idx", columnList = "start_time"),
        @Index(name = "end_idx", columnList = "end_time"),
        @Index(name = "orders_idx", columnList = "orders_processed"),
        @Index(name = "total_idx", columnList = "total_sales"),
        @Index(name = "shift_idx", columnList = "on_shift")
    }
)
public class Shift {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "staff_id", nullable = false)
    private Staff staff;

    @Column(name = "start_time", nullable = false, updatable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time")
    private LocalDateTime endTime;

    @ManyToMany
    @JoinTable(
        name = "shift_tables",
        joinColumns = @JoinColumn(name = "shift_id"),
        inverseJoinColumns = @JoinColumn(name = "table_id")
    )
    private List<TableEntity> assignedSection = new ArrayList<>();

    @Column(name = "orders_processed")
    private int ordersProcessed;

    @Column(name = "total_sales")
    private double totalSales;

    @Column(name = "on_shift")
    private boolean onShift;


    public boolean isOnShift() {
        return onShift;
    }


    @PrePersist
    protected void onShift() {
        startTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onShiftEnd() {
        endTime = LocalDateTime.now();
    }


    @Override
    public String toString() {
        return String.format(
            "staff: %s, start_time: %s, end_time: %s, assigned_sections: %s, orders_processed: %d, total_sales: %.2f",
            staff, startTime, endTime, assignedSection, ordersProcessed, totalSales
        );
    }
    
}
