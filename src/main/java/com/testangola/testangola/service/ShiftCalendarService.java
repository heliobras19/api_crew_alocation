package com.testangola.testangola.service;

import com.testangola.testangola.dto.RotationRequest;
import com.testangola.testangola.dto.RotationResponse;
import com.testangola.testangola.exception.BusinessConflictException;
import com.testangola.testangola.exception.ResourceNotFoundException;
import com.testangola.testangola.models.Employee;
import com.testangola.testangola.models.ShiftCalendar;
import com.testangola.testangola.models.WorkStatusCode;
import com.testangola.testangola.repository.EmployeeRepository;
import com.testangola.testangola.repository.ShiftCalendarRepository;
import com.testangola.testangola.repository.WorkStatusCodeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ShiftCalendarService {

    private final ShiftCalendarRepository shiftCalendarRepository;
    private final EmployeeRepository employeeRepository;
    private final WorkStatusCodeRepository workStatusRepository;

    public ShiftCalendarService(ShiftCalendarRepository shiftCalendarRepository,
                                EmployeeRepository employeeRepository,
                                WorkStatusCodeRepository workStatusRepository) {
        this.shiftCalendarRepository = shiftCalendarRepository;
        this.employeeRepository = employeeRepository;
        this.workStatusRepository = workStatusRepository;
    }

    public List<ShiftCalendar> findAll() {
        return shiftCalendarRepository.findAll();
    }

    public Optional<ShiftCalendar> findById(Long id) {
        return shiftCalendarRepository.findById(id);
    }

    public ShiftCalendar save(ShiftCalendar shiftCalendar) {
        return shiftCalendarRepository.save(shiftCalendar);
    }

    public void deleteById(Long id) {
        shiftCalendarRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return shiftCalendarRepository.existsById(id);
    }

    @Transactional(readOnly = true)
    public RotationResponse previewRotation(RotationRequest request) {
        RotationPlan plan = buildPlan(request);
        return response(plan, 0);
    }

    @Transactional
    public RotationResponse createRotation(RotationRequest request) {
        RotationPlan plan = buildPlan(request);
        if (!plan.conflicts().isEmpty()) {
            throw new BusinessConflictException("A rotação possui conflitos: " + String.join("; ", plan.conflicts()));
        }
        List<ShiftCalendar> saved = shiftCalendarRepository.saveAll(plan.shifts());
        return response(plan, saved.size());
    }

    private RotationPlan buildPlan(RotationRequest request) {
        if (request.getPrimaryEmployeeId().equals(request.getAlternantEmployeeId())) {
            throw new IllegalArgumentException("O titular e o alternante devem ser colaboradores diferentes.");
        }
        Employee primary = employee(request.getPrimaryEmployeeId());
        Employee alternant = employee(request.getAlternantEmployeeId());
        boolean paired = request.getAlternantEmployeeId().equals(primary.getAlternantEmployeeId())
                || request.getPrimaryEmployeeId().equals(alternant.getAlternantEmployeeId());
        if (!paired) {
            throw new IllegalArgumentException("Os colaboradores seleccionados não estão registados como alternantes.");
        }
        WorkStatusCode workStatus = status(request.getWorkStatusId());
        WorkStatusCode offStatus = status(request.getOffStatusId());
        if (workStatus.getId().equals(offStatus.getId())) {
            throw new IllegalArgumentException("Os estados de trabalho e folga devem ser diferentes.");
        }

        List<ShiftCalendar> generated = new ArrayList<>();
        LocalDate cursor = request.getStartDate();
        for (int cycle = 0; cycle < request.getCycles(); cycle++) {
            LocalDate workEnd = cursor.plusDays(request.getWorkDays() - 1L);
            generated.add(shift(primary, cursor, workEnd, workStatus));
            generated.add(shift(alternant, cursor, workEnd, offStatus));

            LocalDate secondStart = workEnd.plusDays(1);
            LocalDate secondEnd = secondStart.plusDays(request.getOffDays() - 1L);
            generated.add(shift(primary, secondStart, secondEnd, offStatus));
            generated.add(shift(alternant, secondStart, secondEnd, workStatus));
            cursor = secondEnd.plusDays(1);
        }

        List<String> conflicts = new ArrayList<>();
        for (ShiftCalendar shift : generated) {
            boolean overlap = shiftCalendarRepository
                    .existsByEmployeeIdAndStartDayLessThanEqualAndEndDayGreaterThanEqual(
                            shift.getEmployee().getId(), shift.getEndDay(), shift.getStartDay());
            if (overlap) {
                conflicts.add(shift.getEmployee().getFullName() + " já possui turno entre "
                        + shift.getStartDay() + " e " + shift.getEndDay());
            }
        }
        return new RotationPlan(generated, conflicts);
    }

    private ShiftCalendar shift(Employee employee, LocalDate start, LocalDate end, WorkStatusCode status) {
        ShiftCalendar shift = new ShiftCalendar();
        shift.setEmployee(employee);
        shift.setStartDay(start);
        shift.setEndDay(end);
        shift.setWorkStatus(status);
        return shift;
    }

    private Employee employee(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Colaborador não encontrado: " + id));
    }

    private WorkStatusCode status(Long id) {
        return workStatusRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estado de trabalho não encontrado: " + id));
    }

    private RotationResponse response(RotationPlan plan, int created) {
        List<RotationResponse.Segment> segments = plan.shifts().stream().map(shift ->
                RotationResponse.Segment.builder()
                        .employeeId(shift.getEmployee().getId())
                        .employeeName(shift.getEmployee().getFullName())
                        .startDay(shift.getStartDay())
                        .endDay(shift.getEndDay())
                        .workStatusId(shift.getWorkStatus().getId())
                        .workStatusName(shift.getWorkStatus().getWorkStatusName())
                        .phase(isWorkStatus(shift.getWorkStatus()) ? "WORK" : "OFF")
                        .build()).toList();
        return RotationResponse.builder().valid(plan.conflicts().isEmpty()).shiftsCreated(created)
                .conflicts(plan.conflicts()).segments(segments).build();
    }

    private boolean isWorkStatus(WorkStatusCode status) {
        String name = Optional.ofNullable(status.getWorkStatusName()).orElse("").toLowerCase();
        return name.contains("work") || name.contains("trabalho") || name.equals("dw");
    }

    private record RotationPlan(List<ShiftCalendar> shifts, List<String> conflicts) {}
}
