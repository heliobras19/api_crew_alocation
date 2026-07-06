package com.testangola.testangola.repository;

import com.testangola.testangola.models.Accommodation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccommodationRepository extends JpaRepository<Accommodation, Long> {
}
