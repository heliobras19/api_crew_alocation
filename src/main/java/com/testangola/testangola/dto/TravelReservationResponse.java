package com.testangola.testangola.dto;

import com.testangola.testangola.models.TransportType;
import com.testangola.testangola.models.TravelStatus;
import com.testangola.testangola.models.TripType;
import lombok.Builder;
import lombok.Value;

import java.time.OffsetDateTime;
import java.util.List;

@Value
@Builder
public class TravelReservationResponse {
    Long id;
    TripType tripType;
    String origin;
    String destination;
    OffsetDateTime departureDateTime;
    OffsetDateTime arrivalDateTime;
    TransportType transportType;
    String referenceNumber;
    TravelStatus status;
    String notes;
    ProjectSummary project;
    List<EmployeeSummary> employees;
    int passengerCount;
    OffsetDateTime createdAt;
    OffsetDateTime updatedAt;

    @Value @Builder
    public static class ProjectSummary {
        Long id;
        String projectName;
    }

    @Value @Builder
    public static class EmployeeSummary {
        Long id;
        String fullName;
        String emailAddress;
        String phoneNumber;
        PositionSummary position;
        CompanySummary company;
    }

    @Value @Builder
    public static class PositionSummary {
        Long id;
        String positionName;
    }

    @Value @Builder
    public static class CompanySummary {
        Long id;
        String companyName;
    }
}
