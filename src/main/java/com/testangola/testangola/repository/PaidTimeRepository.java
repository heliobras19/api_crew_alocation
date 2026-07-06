package com.testangola.testangola.repository;

import com.testangola.testangola.models.PaidTime;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaidTimeRepository extends JpaRepository<PaidTime, Long> {
}
