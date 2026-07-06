package com.testangola.testangola.models;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tbl_accomodations")
public class Accommodation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_accomodation")
    private Long id;

    @Column(name = "accomodation_name")
    private String accommodationName;

    @ManyToMany
    @JoinTable(
            name = "tbl_accomodation_employees",
            joinColumns = @JoinColumn(name = "id_accomodation"),
            inverseJoinColumns = @JoinColumn(name = "id_employee")
    )
    @JsonIgnoreProperties("accommodations")
    private List<Employee> employees;
}
