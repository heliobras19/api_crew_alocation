package com.testangola.testangola.models;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tbl_work_status_code")
public class WorkStatusCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "work_status_id")
    private Long id;

    @Column(name = "work_status_name")
    private String workStatusName;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "workStatus")
    @JsonIgnore
    private List<ShiftCalendar> shiftCalendars;
}
