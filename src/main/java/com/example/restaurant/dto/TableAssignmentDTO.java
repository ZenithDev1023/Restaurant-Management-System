package com.example.restaurant.dto;

import org.antlr.v4.runtime.misc.NotNull;

import com.example.restaurant.model.enums.TableStatus;

import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@Builder
public class TableAssignmentDTO {

    @Id
    @NotNull
    private int tableNumber;

    @NotNull
    private Integer capacity;

    @NotNull
    private TableStatus status;

    @NotNull
    private Integer xPosition;

    @NotNull
    private Integer yPosition;
}
