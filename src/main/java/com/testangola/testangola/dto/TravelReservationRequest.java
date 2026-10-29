package com.testangola.testangola.dto;

import com.testangola.testangola.models.TransportType;
import com.testangola.testangola.models.TravelStatus;
import com.testangola.testangola.models.TripType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;

@Data
public class TravelReservationRequest {
    @NotNull
    private TripType tripType;
    @NotBlank
    @Size(max = 255)
    private String origin;
    @NotBlank
    @Size(max = 255)
    private String destination;
    @NotNull
    private OffsetDateTime departureDateTime;
    private OffsetDateTime arrivalDateTime;
    @NotNull
    private TransportType transportType;
    @Size(max = 255)
    private String referenceNumber;
    @NotNull
    private TravelStatus status;
    private String notes;
    private Long projectId;
    private List<@NotNull Long> employeeIds;
}
