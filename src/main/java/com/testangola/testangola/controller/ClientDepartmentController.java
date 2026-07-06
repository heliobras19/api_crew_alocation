package com.testangola.testangola.controller;

import com.testangola.testangola.models.ClientDepartment;
import com.testangola.testangola.service.ClientDepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client-departments")
public class ClientDepartmentController {

    private final ClientDepartmentService clientDepartmentService;

    public ClientDepartmentController(ClientDepartmentService clientDepartmentService) {
        this.clientDepartmentService = clientDepartmentService;
    }

    @GetMapping
    public List<ClientDepartment> findAll() {
        return clientDepartmentService.findAll();
    }

    @GetMapping("/by-client/{clientId}")
    public List<ClientDepartment> findByClientId(@PathVariable Long clientId) {
        return clientDepartmentService.findByClientId(clientId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientDepartment> findById(@PathVariable Long id) {
        return clientDepartmentService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ClientDepartment create(@RequestBody ClientDepartment clientDepartment) {
        return clientDepartmentService.save(clientDepartment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClientDepartment> update(@PathVariable Long id, @RequestBody ClientDepartment clientDepartment) {
        if (!clientDepartmentService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        clientDepartment.setId(id);
        return ResponseEntity.ok(clientDepartmentService.save(clientDepartment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!clientDepartmentService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        clientDepartmentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
