package com.testangola.testangola.controller;

import com.testangola.testangola.models.CompanyDetails;
import com.testangola.testangola.service.CompanyDetailsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company-details")
public class CompanyDetailsController {

    private final CompanyDetailsService companyDetailsService;

    public CompanyDetailsController(CompanyDetailsService companyDetailsService) {
        this.companyDetailsService = companyDetailsService;
    }

    @GetMapping
    public List<CompanyDetails> findAll() {
        return companyDetailsService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyDetails> findById(@PathVariable Long id) {
        return companyDetailsService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public CompanyDetails create(@RequestBody CompanyDetails companyDetails) {
        return companyDetailsService.save(companyDetails);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyDetails> update(@PathVariable Long id, @RequestBody CompanyDetails companyDetails) {
        if (!companyDetailsService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        companyDetails.setId(id);
        return ResponseEntity.ok(companyDetailsService.save(companyDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!companyDetailsService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        companyDetailsService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
