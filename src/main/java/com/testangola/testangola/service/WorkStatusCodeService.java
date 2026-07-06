package com.testangola.testangola.service;

import com.testangola.testangola.models.WorkStatusCode;
import com.testangola.testangola.repository.WorkStatusCodeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkStatusCodeService {

    private final WorkStatusCodeRepository workStatusCodeRepository;

    public WorkStatusCodeService(WorkStatusCodeRepository workStatusCodeRepository) {
        this.workStatusCodeRepository = workStatusCodeRepository;
    }

    public List<WorkStatusCode> findAll() {
        return workStatusCodeRepository.findAll();
    }

    public Optional<WorkStatusCode> findById(Long id) {
        return workStatusCodeRepository.findById(id);
    }

    public WorkStatusCode save(WorkStatusCode workStatusCode) {
        return workStatusCodeRepository.save(workStatusCode);
    }

    public void deleteById(Long id) {
        workStatusCodeRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return workStatusCodeRepository.existsById(id);
    }
}
