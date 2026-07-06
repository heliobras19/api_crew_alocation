package com.testangola.testangola.repository;

import com.testangola.testangola.models.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
