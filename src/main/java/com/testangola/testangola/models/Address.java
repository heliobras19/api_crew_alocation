package com.testangola.testangola.models;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;
@Getter
@Setter
@Entity
@Table(name = "tbl_address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_address")
    private Long id;

    @Column(name = "adress")
    private String address;

    @Column(name = "state_province")
    private String province;

    @OneToMany(mappedBy = "address")
    @JsonIgnore
    private List<Employee> employees;
}
