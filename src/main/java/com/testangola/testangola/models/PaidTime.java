package com.testangola.testangola.models;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tbl_paid_times")
public class PaidTime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_paid_time")
    private Long id;

    @Column(name = "paid_times")
    private String paidTimes;

    @OneToMany(mappedBy = "paidTime")
    @JsonIgnore
    private List<Employee> employees;
}
