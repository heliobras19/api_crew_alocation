package com.testangola.testangola.service;

import com.testangola.testangola.models.WorkAreaFacilityPlatform;
import com.testangola.testangola.repository.WorkAreaFacilityPlatformRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkAreaFacilityPlatformService {

    private final WorkAreaFacilityPlatformRepository workAreaFacilityPlatformRepository;

    public WorkAreaFacilityPlatformService(WorkAreaFacilityPlatformRepository workAreaFacilityPlatformRepository) {
        this.workAreaFacilityPlatformRepository = workAreaFacilityPlatformRepository;
    }

    public List<WorkAreaFacilityPlatform> findAll() {
        return workAreaFacilityPlatformRepository.findAll();
    }

    public Optional<WorkAreaFacilityPlatform> findById(Long id) {
        return workAreaFacilityPlatformRepository.findById(id);
    }

    public WorkAreaFacilityPlatform save(WorkAreaFacilityPlatform workAreaFacilityPlatform) {
        return workAreaFacilityPlatformRepository.save(workAreaFacilityPlatform);
    }

    public void deleteById(Long id) {
        workAreaFacilityPlatformRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return workAreaFacilityPlatformRepository.existsById(id);
    }
}
