package com.testangola.testangola.repository;

import com.testangola.testangola.models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByProjectId(Long projectId);
    List<Employee> findByTravelReservationId(Long travelReservationId);
}
