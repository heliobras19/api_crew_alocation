package com.testangola.testangola.models;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tbl_travel_reservation")
public class TravelReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_travel_reservation")
    private Long id;

    @Column(name = "route_type")
    private String routeType; // in ou out

    @Column(name = "date")
    private LocalDate date;

    @OneToMany(mappedBy = "travelReservation")
    @JsonIgnore
    private List<Employee> employees;

    @OneToMany(mappedBy = "travelReservation")
    @JsonIgnore
    private List<ShiftCalendar> shiftCalendars;
}
