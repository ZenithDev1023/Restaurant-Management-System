package com.example.restaurant.dto.request;

import jakarta.validation.constraints.NotNull;

import com.example.restaurant.model.enums.TableStatus;

import lombok.Data;


@Data
public class TableAssignmentDTO {

    @NotNull
    private Long tableId;

    @NotNull
    private Long serverId;

    @NotNull
    private Integer capacity;

    @NotNull
    private TableStatus tableStatus;

    @NotNull
    private Integer xPosition;

    @NotNull
    private Integer yPosition;
}
