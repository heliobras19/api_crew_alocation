package com.testangola.testangola.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Table(name = "work_area_facility_platform")
@Entity
public class WorkAreaFacilityPlatform {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "facility_platform_name")
    private String facilityPlatformName;

    @ManyToOne
    @JoinColumn(name = "id_departament")
    @JsonIgnoreProperties({"facilityPlatforms", "employees"})
    private ClientDepartment department;
}
