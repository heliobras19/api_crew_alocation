package com.testangola.testangola.models;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Entity
@Table(name = "tbl_client_departments")
public class ClientDepartment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_departamento")
    private Long id;

    @Column(name = "department_name")
    private String departmentName;

    @ManyToOne
    @JoinColumn(name = "id_client")
    @JsonIgnoreProperties("departments")
    private Client client;

    @OneToMany(mappedBy = "department")
    @JsonIgnore
    private List<WorkAreaFacilityPlatform> facilityPlatforms;

    @OneToMany(mappedBy = "department")
    @JsonIgnore
    private List<Employee> employees;
}
