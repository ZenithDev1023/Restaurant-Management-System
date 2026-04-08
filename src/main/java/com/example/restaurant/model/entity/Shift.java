package com.example.restaurant.model.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.antlr.v4.runtime.misc.NotNull;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
public class Shift {

    // Fields
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @NotNull
    private Staff staff;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    @Column(name = "assigned_section", nullable = false)
    private List<Table> assignedSection;

    @Column(name = "orders_processed", nullable = false)
    private int ordersProcessed;

    @Column(name = "total_sales", nullable = false)
    private double totalSales;


    public Shift(int id, Staff staff, LocalDateTime startTime, LocalDateTime endTime, List<Table> assignedSection, int ordersProcessed, double totalSales) {
        this.id = id;
        this.staff = staff;
        this.startTime = startTime;
        this.endTime = endTime;
        this.assignedSection = assignedSection;
        this.ordersProcessed = ordersProcessed;
        this.totalSales = totalSales;
    }



    @Override
    public String toString() {
        return String.format(
            "staff: %s, start_time: %s, end_time: %s, assigned_sections: %s, orders_processed: %d, total_sales: %.2f",
            staff, startTime, endTime, assignedSection, ordersProcessed, totalSales
        );
    }
    
}
