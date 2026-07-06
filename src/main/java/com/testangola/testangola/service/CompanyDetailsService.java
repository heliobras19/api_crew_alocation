package com.testangola.testangola.service;

import com.testangola.testangola.models.CompanyDetails;
import com.testangola.testangola.repository.CompanyDetailsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyDetailsService {

    private final CompanyDetailsRepository companyDetailsRepository;

    public CompanyDetailsService(CompanyDetailsRepository companyDetailsRepository) {
        this.companyDetailsRepository = companyDetailsRepository;
    }

    public List<CompanyDetails> findAll() {
        return companyDetailsRepository.findAll();
    }

    public Optional<CompanyDetails> findById(Long id) {
        return companyDetailsRepository.findById(id);
    }

    public CompanyDetails save(CompanyDetails companyDetails) {
        return companyDetailsRepository.save(companyDetails);
    }

    public void deleteById(Long id) {
        companyDetailsRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return companyDetailsRepository.existsById(id);
    }
}
