package com.testangola.testangola.dto;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;
import java.util.List;

@Value
@Builder
public class RotationResponse {
    boolean valid;
    int shiftsCreated;
    List<String> conflicts;
    List<Segment> segments;

    @Value
    @Builder
    public static class Segment {
        Long employeeId;
        String employeeName;
        LocalDate startDay;
        LocalDate endDay;
        Long workStatusId;
        String workStatusName;
        String phase;
    }
}
