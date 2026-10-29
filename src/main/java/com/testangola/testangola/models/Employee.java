package com.testangola.testangola.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "tbl_employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_employee")
    private Long id;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "gender")
    private String gender;

    @Column(name = "birth_day")
    private LocalDate birthDay;

    @Column(name = "employee_type")
    private String employeeType;

    @Column(name = "hire_date")
    private LocalDate hireDate;

    @Column(name = "status")
    private String status; // Active ou inactive

    @Column(name = "dawinci")
    private String daWinci;

    @Column(name = "id_employee_alternant")
    private Long alternantEmployeeId;

    @Column(name = "email_address")
    private String emailAddress;

    @Column(name = "phone_number")
    private String phoneNumber;

    @ManyToOne
    @JoinColumn(name = "id_company")
    @JsonIgnoreProperties("employees")
    private CompanyDetails company;

    @Column(name = "nationality")
    private String nationality;


    @Column(name = "residence")
    private String residence;

    @ManyToOne
    @JoinColumn(name = "id_address")
    @JsonIgnoreProperties("employees")
    private Address address;

    @ManyToOne
    @JoinColumn(name = "id_position")
    @JsonIgnoreProperties("employees")
    private Position position;

    @ManyToOne
    @JoinColumn(name = "id_departament")
    @JsonIgnoreProperties({"employees", "facilityPlatforms"})
    private ClientDepartment department;

    @ManyToMany(mappedBy = "employees")
    @JsonIgnore
    private List<Accommodation> accommodations;

    @ManyToOne
    @JoinColumn(name = "id_travel_reservation")
    @JsonIgnoreProperties({"employees", "shiftCalendars"})
    private TravelReservation travelReservation;

    @ManyToMany(mappedBy = "employees")
    @JsonIgnore
    private Set<TravelReservation> travelReservations;

    @ManyToOne
    @JoinColumn(name = "project_id")
    @JsonIgnoreProperties("employees")
    private Project project;

    @ManyToOne
    @JoinColumn(name = "id_paid_time")
    @JsonIgnoreProperties("employees")
    private PaidTime paidTime;

    @OneToMany(mappedBy = "employee")
    @JsonIgnore
    private List<ShiftCalendar> shiftCalendars;
}
