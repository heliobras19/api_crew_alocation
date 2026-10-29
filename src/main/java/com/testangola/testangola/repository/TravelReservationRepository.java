package com.testangola.testangola.repository;

import com.testangola.testangola.models.TravelReservation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface TravelReservationRepository extends JpaRepository<TravelReservation, Long>, JpaSpecificationExecutor<TravelReservation> {
    @Override
    @EntityGraph(attributePaths = {"project", "employees", "employees.position", "employees.company"})
    Optional<TravelReservation> findById(Long id);
}
