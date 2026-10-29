package com.testangola.testangola.service;

import com.testangola.testangola.dto.TravelReservationRequest;
import com.testangola.testangola.dto.TravelReservationResponse;
import com.testangola.testangola.exception.BusinessConflictException;
import com.testangola.testangola.exception.ResourceNotFoundException;
import com.testangola.testangola.models.*;
import com.testangola.testangola.repository.*;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.*;
import java.util.*;

@Service
public class TravelReservationService {
    private static final ZoneId API_ZONE = ZoneId.of("Africa/Luanda");
    private final TravelReservationRepository reservations;
    private final ProjectRepository projects;
    private final EmployeeRepository employees;
    private final ShiftCalendarRepository shifts;

    public TravelReservationService(TravelReservationRepository reservations, ProjectRepository projects,
                                    EmployeeRepository employees, ShiftCalendarRepository shifts) {
        this.reservations = reservations;
        this.projects = projects;
        this.employees = employees;
        this.shifts = shifts;
    }

    @Transactional(readOnly = true)
    public Page<TravelReservationResponse> findAll(Long projectId, Long employeeId, TravelStatus status,
            TripType tripType, TransportType transportType, LocalDate from, LocalDate to,
            String search, Pageable pageable) {
        Set<String> sortable = Set.of("id", "tripType", "origin", "destination", "departureDateTime",
                "arrivalDateTime", "transportType", "referenceNumber", "status", "createdAt", "updatedAt");
        pageable.getSort().forEach(order -> {
            if (!sortable.contains(order.getProperty()))
                throw new IllegalArgumentException("Campo de ordenação inválido: " + order.getProperty());
        });
        if (from != null && to != null && from.isAfter(to))
            throw new IllegalArgumentException("A data inicial não pode ser posterior à data final.");
        return reservations.findAll(filters(projectId, employeeId, status, tripType, transportType,
                from, to, search), pageable).map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public TravelReservationResponse findById(Long id) { return toResponse(entity(id)); }

    @Transactional
    public TravelReservationResponse create(TravelReservationRequest request) {
        validate(request);
        TravelReservation reservation = new TravelReservation();
        apply(reservation, request, true);
        return toResponse(reservations.save(reservation));
    }

    @Transactional
    public TravelReservationResponse update(Long id, TravelReservationRequest request) {
        validate(request);
        TravelReservation reservation = entity(id);
        if (request.getEmployeeIds() != null && passengersChanged(reservation, request.getEmployeeIds()))
            ensurePassengersCanChange(reservation);
        apply(reservation, request, false);
        return toResponse(reservations.save(reservation));
    }

    @Transactional
    public TravelReservationResponse addEmployee(Long id, Long employeeId) {
        TravelReservation reservation = entity(id);
        if (reservation.getEmployees().stream().anyMatch(e -> e.getId().equals(employeeId)))
            return toResponse(reservation);
        ensurePassengersCanChange(reservation);
        Employee employee = employees.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Colaborador não encontrado: " + employeeId));
        reservation.getEmployees().add(employee);
        return toResponse(reservations.save(reservation));
    }

    @Transactional
    public TravelReservationResponse removeEmployee(Long id, Long employeeId) {
        TravelReservation reservation = entity(id);
        Optional<Employee> passenger = reservation.getEmployees().stream()
                .filter(e -> e.getId().equals(employeeId)).findFirst();
        if (passenger.isEmpty()) return toResponse(reservation);
        ensurePassengersCanChange(reservation);
        reservation.getEmployees().remove(passenger.get());
        return toResponse(reservations.save(reservation));
    }

    @Transactional
    public void delete(Long id) {
        TravelReservation reservation = entity(id);
        reservation.getEmployees().clear();
        shifts.findByTravelReservationId(id).forEach(shift -> shift.setTravelReservation(null));
        employees.findByTravelReservationId(id).forEach(employee -> employee.setTravelReservation(null));
        reservations.delete(reservation);
    }

    private void apply(TravelReservation r, TravelReservationRequest q, boolean creating) {
        r.setTripType(q.getTripType()); r.setOrigin(q.getOrigin().trim());
        r.setDestination(q.getDestination().trim()); r.setDepartureDateTime(q.getDepartureDateTime());
        r.setArrivalDateTime(q.getArrivalDateTime()); r.setTransportType(q.getTransportType());
        r.setReferenceNumber(trimToNull(q.getReferenceNumber())); r.setStatus(q.getStatus());
        r.setNotes(trimToNull(q.getNotes())); r.setProject(resolveProject(q.getProjectId()));
        if (creating || q.getEmployeeIds() != null) r.setEmployees(resolveEmployees(q.getEmployeeIds()));
    }

    private void validate(TravelReservationRequest q) {
        if (q.getOrigin() != null && q.getDestination() != null
                && q.getOrigin().trim().equalsIgnoreCase(q.getDestination().trim()))
            throw new IllegalArgumentException("A origem deve ser diferente do destino.");
        if (q.getArrivalDateTime() != null && q.getDepartureDateTime() != null
                && q.getArrivalDateTime().isBefore(q.getDepartureDateTime()))
            throw new IllegalArgumentException("A chegada não pode ser anterior à partida.");
        if (q.getEmployeeIds() != null && new HashSet<>(q.getEmployeeIds()).size() != q.getEmployeeIds().size())
            throw new BusinessConflictException("Um colaborador não pode aparecer duas vezes na mesma viagem.");
    }

    private Project resolveProject(Long id) {
        if (id == null) return null;
        return projects.findById(id).orElseThrow(() -> new ResourceNotFoundException("Projecto não encontrado: " + id));
    }

    private Set<Employee> resolveEmployees(List<Long> ids) {
        if (ids == null || ids.isEmpty()) return new LinkedHashSet<>();
        List<Employee> found = employees.findAllById(ids);
        Map<Long, Employee> byId = new HashMap<>();
        found.forEach(e -> byId.put(e.getId(), e));
        List<Long> missing = ids.stream().filter(id -> !byId.containsKey(id)).toList();
        if (!missing.isEmpty()) throw new ResourceNotFoundException("Colaboradores não encontrados: " + missing);
        LinkedHashSet<Employee> ordered = new LinkedHashSet<>();
        ids.forEach(id -> ordered.add(byId.get(id)));
        return ordered;
    }

    private boolean passengersChanged(TravelReservation r, List<Long> requested) {
        Set<Long> current = new HashSet<>(r.getEmployees().stream().map(Employee::getId).toList());
        return !current.equals(new HashSet<>(requested));
    }

    private void ensurePassengersCanChange(TravelReservation r) {
        if (r.getStatus() == TravelStatus.COMPLETED || r.getStatus() == TravelStatus.CANCELLED)
            throw new BusinessConflictException("Viagens concluídas ou canceladas não permitem alterar passageiros.");
    }

    private TravelReservation entity(Long id) {
        return reservations.findById(id).orElseThrow(() -> new ResourceNotFoundException("Viagem não encontrada: " + id));
    }

    private Specification<TravelReservation> filters(Long projectId, Long employeeId, TravelStatus status,
            TripType tripType, TransportType transportType, LocalDate from, LocalDate to, String search) {
        return (root, query, cb) -> {
            query.distinct(true);
            List<Predicate> p = new ArrayList<>();
            if (projectId != null) p.add(cb.equal(root.get("project").get("id"), projectId));
            if (employeeId != null) p.add(cb.equal(root.join("employees", JoinType.INNER).get("id"), employeeId));
            if (status != null) p.add(cb.equal(root.get("status"), status));
            if (tripType != null) p.add(cb.equal(root.get("tripType"), tripType));
            if (transportType != null) p.add(cb.equal(root.get("transportType"), transportType));
            if (from != null) p.add(cb.greaterThanOrEqualTo(root.get("departureDateTime"),
                    from.atStartOfDay(API_ZONE).toOffsetDateTime()));
            if (to != null) p.add(cb.lessThan(root.get("departureDateTime"),
                    to.plusDays(1).atStartOfDay(API_ZONE).toOffsetDateTime()));
            if (StringUtils.hasText(search)) {
                String value = "%" + search.trim().toLowerCase(Locale.ROOT) + "%";
                var project = root.join("project", JoinType.LEFT);
                var employee = root.join("employees", JoinType.LEFT);
                p.add(cb.or(cb.like(cb.lower(root.get("origin")), value),
                        cb.like(cb.lower(root.get("destination")), value),
                        cb.like(cb.lower(root.get("referenceNumber")), value),
                        cb.like(cb.lower(project.get("projectName")), value),
                        cb.like(cb.lower(employee.get("fullName")), value)));
            }
            return cb.and(p.toArray(Predicate[]::new));
        };
    }

    private TravelReservationResponse toResponse(TravelReservation r) {
        List<TravelReservationResponse.EmployeeSummary> passengerList = r.getEmployees().stream()
                .sorted(Comparator.comparing(Employee::getFullName, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)))
                .map(this::employeeSummary).toList();
        Project project = r.getProject();
        return TravelReservationResponse.builder().id(r.getId()).tripType(r.getTripType()).origin(r.getOrigin())
                .destination(r.getDestination()).departureDateTime(r.getDepartureDateTime())
                .arrivalDateTime(r.getArrivalDateTime()).transportType(r.getTransportType())
                .referenceNumber(r.getReferenceNumber()).status(r.getStatus()).notes(r.getNotes())
                .project(project == null ? null : TravelReservationResponse.ProjectSummary.builder()
                        .id(project.getId()).projectName(project.getProjectName()).build())
                .employees(passengerList).passengerCount(passengerList.size())
                .createdAt(r.getCreatedAt()).updatedAt(r.getUpdatedAt()).build();
    }

    private TravelReservationResponse.EmployeeSummary employeeSummary(Employee e) {
        Position position = e.getPosition(); CompanyDetails company = e.getCompany();
        return TravelReservationResponse.EmployeeSummary.builder().id(e.getId()).fullName(e.getFullName())
                .emailAddress(e.getEmailAddress()).phoneNumber(e.getPhoneNumber())
                .position(position == null ? null : TravelReservationResponse.PositionSummary.builder()
                        .id(position.getId()).positionName(position.getPositionName()).build())
                .company(company == null ? null : TravelReservationResponse.CompanySummary.builder()
                        .id(company.getId()).companyName(company.getCompanyName()).build()).build();
    }

    private String trimToNull(String value) { return StringUtils.hasText(value) ? value.trim() : null; }
}
