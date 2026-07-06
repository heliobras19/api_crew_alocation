package com.testangola.testangola.service;

import com.testangola.testangola.models.PaidTime;
import com.testangola.testangola.repository.PaidTimeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaidTimeService {

    private final PaidTimeRepository paidTimeRepository;

    public PaidTimeService(PaidTimeRepository paidTimeRepository) {
        this.paidTimeRepository = paidTimeRepository;
    }

    public List<PaidTime> findAll() {
        return paidTimeRepository.findAll();
    }

    public Optional<PaidTime> findById(Long id) {
        return paidTimeRepository.findById(id);
    }

    public PaidTime save(PaidTime paidTime) {
        return paidTimeRepository.save(paidTime);
    }

    public void deleteById(Long id) {
        paidTimeRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return paidTimeRepository.existsById(id);
    }
}
