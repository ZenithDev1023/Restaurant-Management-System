package com.example.restaurant.dto;

import java.util.List;

import org.antlr.v4.runtime.misc.NotNull;

import com.example.restaurant.model.entity.Table;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@Builder
public class SalesReportDTO {

    @NotNull
    private List<Table> tablesServed;

    @NotNull
    private double totalSales;

    
    
}
