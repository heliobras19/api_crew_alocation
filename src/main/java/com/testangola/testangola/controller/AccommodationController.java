package com.testangola.testangola.controller;

import com.testangola.testangola.models.Accommodation;
import com.testangola.testangola.service.AccommodationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accommodations")
public class AccommodationController {

    private final AccommodationService accommodationService;

    public AccommodationController(AccommodationService accommodationService) {
        this.accommodationService = accommodationService;
    }

    @GetMapping
    public List<Accommodation> findAll() {
        return accommodationService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Accommodation> findById(@PathVariable Long id) {
        return accommodationService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Accommodation create(@RequestBody Accommodation accommodation) {
        return accommodationService.save(accommodation);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Accommodation> update(@PathVariable Long id, @RequestBody Accommodation accommodation) {
        if (!accommodationService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        accommodation.setId(id);
        return ResponseEntity.ok(accommodationService.save(accommodation));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!accommodationService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        accommodationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
