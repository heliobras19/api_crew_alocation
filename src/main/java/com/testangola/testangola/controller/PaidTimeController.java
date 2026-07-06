package com.testangola.testangola.controller;

import com.testangola.testangola.models.PaidTime;
import com.testangola.testangola.service.PaidTimeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paid-times")
public class PaidTimeController {

    private final PaidTimeService paidTimeService;

    public PaidTimeController(PaidTimeService paidTimeService) {
        this.paidTimeService = paidTimeService;
    }

    @GetMapping
    public List<PaidTime> findAll() {
        return paidTimeService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaidTime> findById(@PathVariable Long id) {
        return paidTimeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public PaidTime create(@RequestBody PaidTime paidTime) {
        return paidTimeService.save(paidTime);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaidTime> update(@PathVariable Long id, @RequestBody PaidTime paidTime) {
        if (!paidTimeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        paidTime.setId(id);
        return ResponseEntity.ok(paidTimeService.save(paidTime));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!paidTimeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        paidTimeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
