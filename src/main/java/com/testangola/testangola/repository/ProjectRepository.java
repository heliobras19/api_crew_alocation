package com.testangola.testangola.repository;

import com.testangola.testangola.models.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
