package com.testangola.testangola.controller;

import com.testangola.testangola.models.Position;
import com.testangola.testangola.service.PositionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/positions")
public class PositionController {

    private final PositionService positionService;

    public PositionController(PositionService positionService) {
        this.positionService = positionService;
    }

    @GetMapping
    public List<Position> findAll() {
        return positionService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Position> findById(@PathVariable Long id) {
        return positionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Position create(@RequestBody Position position) {
        return positionService.save(position);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Position> update(@PathVariable Long id, @RequestBody Position position) {
        if (!positionService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        position.setId(id);
        return ResponseEntity.ok(positionService.save(position));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!positionService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        positionService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
