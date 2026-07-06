package com.testangola.testangola.controller;

import com.testangola.testangola.models.TravelReservation;
import com.testangola.testangola.service.TravelReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/travel-reservations")
public class TravelReservationController {

    private final TravelReservationService travelReservationService;

    public TravelReservationController(TravelReservationService travelReservationService) {
        this.travelReservationService = travelReservationService;
    }

    @GetMapping
    public List<TravelReservation> findAll() {
        return travelReservationService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TravelReservation> findById(@PathVariable Long id) {
        return travelReservationService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public TravelReservation create(@RequestBody TravelReservation travelReservation) {
        return travelReservationService.save(travelReservation);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TravelReservation> update(@PathVariable Long id, @RequestBody TravelReservation travelReservation) {
        if (!travelReservationService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        travelReservation.setId(id);
        return ResponseEntity.ok(travelReservationService.save(travelReservation));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!travelReservationService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        travelReservationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
