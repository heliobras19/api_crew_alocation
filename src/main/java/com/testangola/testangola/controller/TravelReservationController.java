package com.testangola.testangola.controller;

import com.testangola.testangola.dto.TravelReservationRequest;
import com.testangola.testangola.dto.TravelReservationResponse;
import com.testangola.testangola.models.TransportType;
import com.testangola.testangola.models.TravelStatus;
import com.testangola.testangola.models.TripType;
import com.testangola.testangola.service.TravelReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/travel-reservations")
@Tag(name = "Travel Reservations", description = "Gestão de mobilizações e passageiros")
public class TravelReservationController {
    private final TravelReservationService service;

    public TravelReservationController(TravelReservationService service) { this.service = service; }

    @GetMapping
    @Operation(summary = "Lista viagens com filtros, paginação e ordenação")
    public ResponseEntity<List<TravelReservationResponse>> findAll(
            @RequestParam(required = false) Long projectId,
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) TravelStatus status,
            @RequestParam(required = false) TripType tripType,
            @RequestParam(required = false) TransportType transportType,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(required = false) String search,
            @PageableDefault(size = 20, sort = "departureDateTime") Pageable pageable) {
        Page<TravelReservationResponse> page = service.findAll(projectId, employeeId, status, tripType,
                transportType, from, to, search, pageable);
        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Total-Count", String.valueOf(page.getTotalElements()));
        headers.add("X-Total-Pages", String.valueOf(page.getTotalPages()));
        headers.add("X-Page", String.valueOf(page.getNumber()));
        headers.add("X-Page-Size", String.valueOf(page.getSize()));
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtém uma viagem")
    public TravelReservationResponse findById(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @Operation(summary = "Cria uma viagem")
    public ResponseEntity<TravelReservationResponse> create(@Valid @RequestBody TravelReservationRequest request) {
        return ResponseEntity.status(201).body(service.create(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualiza uma viagem")
    public TravelReservationResponse update(@PathVariable Long id,
                                             @Valid @RequestBody TravelReservationRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina uma viagem sem eliminar entidades relacionadas")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/employees/{employeeId}")
    @Operation(summary = "Adiciona um passageiro de forma idempotente")
    public TravelReservationResponse addEmployee(@PathVariable Long id, @PathVariable Long employeeId) {
        return service.addEmployee(id, employeeId);
    }

    @DeleteMapping("/{id}/employees/{employeeId}")
    @Operation(summary = "Remove um passageiro de forma idempotente")
    public TravelReservationResponse removeEmployee(@PathVariable Long id, @PathVariable Long employeeId) {
        return service.removeEmployee(id, employeeId);
    }
}
