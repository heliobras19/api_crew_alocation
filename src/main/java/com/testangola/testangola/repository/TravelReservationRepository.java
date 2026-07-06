package com.testangola.testangola.repository;

import com.testangola.testangola.models.TravelReservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelReservationRepository extends JpaRepository<TravelReservation, Long> {
}
