package com.testangola.testangola.repository;

import com.testangola.testangola.models.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
