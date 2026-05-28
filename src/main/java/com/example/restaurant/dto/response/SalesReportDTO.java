package com.example.restaurant.dto.response;

import java.util.List;

import jakarta.validation.constraints.NotNull;


import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class SalesReportDTO {

    @NotNull
    private List<Long> tableIds;

    @NotNull
    private double totalSales;

}
