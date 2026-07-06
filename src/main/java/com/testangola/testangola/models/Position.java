package com.testangola.testangola.models;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tbl_position")
public class Position {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_position_code")
    private Long id;

    @Column(name = "position_name")
    private String positionName;

    @Column(name = "position_type")
    private String positionType; // tech ou admin

    @OneToMany(mappedBy = "position")
    @JsonIgnore
    private List<Employee> employees;
}
