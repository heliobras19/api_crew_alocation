package com.testangola.testangola.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class ProjectRequest {

    private String projectName;
    private String workOrder;
    private String chargeCodeAfeCostCenter;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long facilityPlatformId;
    private List<Long> employeeIds;
}
