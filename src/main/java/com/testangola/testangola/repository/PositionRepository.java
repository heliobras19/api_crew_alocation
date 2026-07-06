package com.testangola.testangola.repository;

import com.testangola.testangola.models.Position;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PositionRepository extends JpaRepository<Position, Long> {
}
