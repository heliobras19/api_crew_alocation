package com.testangola.testangola.service;

import com.testangola.testangola.models.Accommodation;
import com.testangola.testangola.repository.AccommodationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccommodationService {

    private final AccommodationRepository accommodationRepository;

    public AccommodationService(AccommodationRepository accommodationRepository) {
        this.accommodationRepository = accommodationRepository;
    }

    public List<Accommodation> findAll() {
        return accommodationRepository.findAll();
    }

    public Optional<Accommodation> findById(Long id) {
        return accommodationRepository.findById(id);
    }

    public Accommodation save(Accommodation accommodation) {
        return accommodationRepository.save(accommodation);
    }

    public void deleteById(Long id) {
        accommodationRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return accommodationRepository.existsById(id);
    }
}
