package com.testangola.testangola.repository;

import com.testangola.testangola.models.CompanyDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyDetailsRepository extends JpaRepository<CompanyDetails, Long> {
}
