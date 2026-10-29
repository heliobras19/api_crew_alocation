package com.testangola.testangola.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tbl_projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id")
    private Long id;

    @Column(name = "project_name")
    private String projectName;

    @Column(name = "work_order")
    private String workOrder;

    @Column(name = "charge_code_afe_cost_center")
    private String chargeCodeAfeCostCenter;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @ManyToOne
    @JoinColumn(name = "id_facility_platform")
    @JsonIgnoreProperties("department")
    private WorkAreaFacilityPlatform facilityPlatform;

    @OneToMany(mappedBy = "project")
    @JsonIgnore
    private List<Employee> employees;

    @OneToMany(mappedBy = "project")
    @JsonIgnore
    private List<TravelReservation> travelReservations;
}
