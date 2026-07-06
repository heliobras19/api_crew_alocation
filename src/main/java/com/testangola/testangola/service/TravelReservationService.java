package com.testangola.testangola.service;

import com.testangola.testangola.models.TravelReservation;
import com.testangola.testangola.repository.TravelReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TravelReservationService {

    private final TravelReservationRepository travelReservationRepository;

    public TravelReservationService(TravelReservationRepository travelReservationRepository) {
        this.travelReservationRepository = travelReservationRepository;
    }

    public List<TravelReservation> findAll() {
        return travelReservationRepository.findAll();
    }

    public Optional<TravelReservation> findById(Long id) {
        return travelReservationRepository.findById(id);
    }

    public TravelReservation save(TravelReservation travelReservation) {
        return travelReservationRepository.save(travelReservation);
    }

    public void deleteById(Long id) {
        travelReservationRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return travelReservationRepository.existsById(id);
    }
}
