package com.testangola.testangola.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class RotationRequest {
    @NotNull
    private Long primaryEmployeeId;
    @NotNull
    private Long alternantEmployeeId;
    @NotNull
    private LocalDate startDate;
    @Min(1) @Max(90)
    private int workDays;
    @Min(1) @Max(90)
    private int offDays;
    @Min(1) @Max(24)
    private int cycles;
    @NotNull
    private Long workStatusId;
    @NotNull
    private Long offStatusId;
}
