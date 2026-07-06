package com.testangola.testangola.controller;

import com.testangola.testangola.models.WorkStatusCode;
import com.testangola.testangola.service.WorkStatusCodeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/work-status-codes")
public class WorkStatusCodeController {

    private final WorkStatusCodeService workStatusCodeService;

    public WorkStatusCodeController(WorkStatusCodeService workStatusCodeService) {
        this.workStatusCodeService = workStatusCodeService;
    }

    @GetMapping
    public List<WorkStatusCode> findAll() {
        return workStatusCodeService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkStatusCode> findById(@PathVariable Long id) {
        return workStatusCodeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public WorkStatusCode create(@RequestBody WorkStatusCode workStatusCode) {
        return workStatusCodeService.save(workStatusCode);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkStatusCode> update(@PathVariable Long id, @RequestBody WorkStatusCode workStatusCode) {
        if (!workStatusCodeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        workStatusCode.setId(id);
        return ResponseEntity.ok(workStatusCodeService.save(workStatusCode));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!workStatusCodeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        workStatusCodeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
