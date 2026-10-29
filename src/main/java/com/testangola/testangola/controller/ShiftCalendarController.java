package com.testangola.testangola.controller;

import com.testangola.testangola.models.ShiftCalendar;
import com.testangola.testangola.dto.RotationRequest;
import com.testangola.testangola.dto.RotationResponse;
import jakarta.validation.Valid;
import com.testangola.testangola.service.ShiftCalendarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shift-calendars")
public class ShiftCalendarController {

    private final ShiftCalendarService shiftCalendarService;

    public ShiftCalendarController(ShiftCalendarService shiftCalendarService) {
        this.shiftCalendarService = shiftCalendarService;
    }

    @GetMapping
    public List<ShiftCalendar> findAll() {
        return shiftCalendarService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShiftCalendar> findById(@PathVariable Long id) {
        return shiftCalendarService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ShiftCalendar create(@RequestBody ShiftCalendar shiftCalendar) {
        return shiftCalendarService.save(shiftCalendar);
    }

    @PostMapping("/rotations/preview")
    public RotationResponse previewRotation(@Valid @RequestBody RotationRequest request) {
        return shiftCalendarService.previewRotation(request);
    }

    @PostMapping("/rotations")
    public ResponseEntity<RotationResponse> createRotation(@Valid @RequestBody RotationRequest request) {
        return ResponseEntity.status(201).body(shiftCalendarService.createRotation(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShiftCalendar> update(@PathVariable Long id, @RequestBody ShiftCalendar shiftCalendar) {
        if (!shiftCalendarService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        shiftCalendar.setId(id);
        return ResponseEntity.ok(shiftCalendarService.save(shiftCalendar));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!shiftCalendarService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        shiftCalendarService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
