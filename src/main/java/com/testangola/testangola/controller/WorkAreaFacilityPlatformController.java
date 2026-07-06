package com.testangola.testangola.controller;

import com.testangola.testangola.models.WorkAreaFacilityPlatform;
import com.testangola.testangola.service.WorkAreaFacilityPlatformService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/work-area-facility-platforms")
public class WorkAreaFacilityPlatformController {

    private final WorkAreaFacilityPlatformService workAreaFacilityPlatformService;

    public WorkAreaFacilityPlatformController(WorkAreaFacilityPlatformService workAreaFacilityPlatformService) {
        this.workAreaFacilityPlatformService = workAreaFacilityPlatformService;
    }

    @GetMapping
    public List<WorkAreaFacilityPlatform> findAll() {
        return workAreaFacilityPlatformService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkAreaFacilityPlatform> findById(@PathVariable Long id) {
        return workAreaFacilityPlatformService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public WorkAreaFacilityPlatform create(@RequestBody WorkAreaFacilityPlatform workAreaFacilityPlatform) {
        return workAreaFacilityPlatformService.save(workAreaFacilityPlatform);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkAreaFacilityPlatform> update(@PathVariable Long id, @RequestBody WorkAreaFacilityPlatform workAreaFacilityPlatform) {
        if (!workAreaFacilityPlatformService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        workAreaFacilityPlatform.setId(id);
        return ResponseEntity.ok(workAreaFacilityPlatformService.save(workAreaFacilityPlatform));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!workAreaFacilityPlatformService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        workAreaFacilityPlatformService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
