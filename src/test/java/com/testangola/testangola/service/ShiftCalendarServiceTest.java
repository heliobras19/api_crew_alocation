package com.testangola.testangola.service;

import com.testangola.testangola.dto.RotationRequest;
import com.testangola.testangola.exception.BusinessConflictException;
import com.testangola.testangola.models.Employee;
import com.testangola.testangola.models.WorkStatusCode;
import com.testangola.testangola.repository.EmployeeRepository;
import com.testangola.testangola.repository.ShiftCalendarRepository;
import com.testangola.testangola.repository.WorkStatusCodeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ShiftCalendarServiceTest {
    @Mock ShiftCalendarRepository shifts;
    @Mock EmployeeRepository employees;
    @Mock WorkStatusCodeRepository statuses;
    ShiftCalendarService service;
    RotationRequest request;

    @BeforeEach
    void setUp() {
        service = new ShiftCalendarService(shifts, employees, statuses);
        Employee primary = employee(1L, "Manuel", 2L);
        Employee alternant = employee(2L, "António", 1L);
        when(employees.findById(1L)).thenReturn(Optional.of(primary));
        when(employees.findById(2L)).thenReturn(Optional.of(alternant));
        when(statuses.findById(10L)).thenReturn(Optional.of(status(10L, "DW")));
        when(statuses.findById(11L)).thenReturn(Optional.of(status(11L, "DO")));

        request = new RotationRequest();
        request.setPrimaryEmployeeId(1L);
        request.setAlternantEmployeeId(2L);
        request.setStartDate(LocalDate.of(2026, 11, 1));
        request.setWorkDays(14);
        request.setOffDays(14);
        request.setCycles(2);
        request.setWorkStatusId(10L);
        request.setOffStatusId(11L);
    }

    @Test
    void previewBuildsInverseRotationForBothEmployees() {
        when(shifts.existsByEmployeeIdAndStartDayLessThanEqualAndEndDayGreaterThanEqual(
                anyLong(), any(LocalDate.class), any(LocalDate.class))).thenReturn(false);

        var response = service.previewRotation(request);

        assertThat(response.isValid()).isTrue();
        assertThat(response.getSegments()).hasSize(8);
        assertThat(response.getSegments().getFirst().getEmployeeName()).isEqualTo("Manuel");
        assertThat(response.getSegments().getFirst().getStartDay()).isEqualTo(LocalDate.of(2026, 11, 1));
        assertThat(response.getSegments().getFirst().getEndDay()).isEqualTo(LocalDate.of(2026, 11, 14));
        assertThat(response.getSegments().get(1).getPhase()).isEqualTo("OFF");
    }

    @Test
    void createRejectsEntireRotationWhenAnyPeriodOverlaps() {
        when(shifts.existsByEmployeeIdAndStartDayLessThanEqualAndEndDayGreaterThanEqual(
                anyLong(), any(LocalDate.class), any(LocalDate.class))).thenReturn(true);

        assertThatThrownBy(() -> service.createRotation(request))
                .isInstanceOf(BusinessConflictException.class)
                .hasMessageContaining("conflitos");
        verify(shifts, never()).saveAll(any());
    }

    private Employee employee(Long id, String name, Long alternantId) {
        Employee employee = new Employee();
        employee.setId(id);
        employee.setFullName(name);
        employee.setAlternantEmployeeId(alternantId);
        return employee;
    }

    private WorkStatusCode status(Long id, String name) {
        WorkStatusCode status = new WorkStatusCode();
        status.setId(id);
        status.setWorkStatusName(name);
        return status;
    }
}
