package com.testangola.testangola.repository;

import com.testangola.testangola.models.ClientDepartment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientDepartmentRepository extends JpaRepository<ClientDepartment, Long> {

    List<ClientDepartment> findByClientId(Long clientId);
}
