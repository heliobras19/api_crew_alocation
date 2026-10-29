package com.testangola.testangola.service;

import com.testangola.testangola.dto.TravelReservationRequest;
import com.testangola.testangola.exception.BusinessConflictException;
import com.testangola.testangola.exception.ResourceNotFoundException;
import com.testangola.testangola.models.*;
import com.testangola.testangola.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.*;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TravelReservationServiceTest {
    @Mock TravelReservationRepository reservations;
    @Mock ProjectRepository projects;
    @Mock EmployeeRepository employees;
    @Mock ShiftCalendarRepository shifts;
    TravelReservationService service;

    @BeforeEach
    void setUp() {
        service = new TravelReservationService(reservations, projects, employees, shifts);
        lenient().when(reservations.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void createsTravelWithProjectAndPassengers() {
        Project project = new Project(); project.setId(12L); project.setProjectName("Kaombo");
        Employee first = employee(4L, "Ana"); Employee second = employee(8L, "Beto");
        when(projects.findById(12L)).thenReturn(Optional.of(project));
        when(employees.findAllById(List.of(4L, 8L))).thenReturn(List.of(first, second));

        var response = service.create(validRequest(TravelStatus.CONFIRMED, List.of(4L, 8L), 12L));

        assertThat(response.getPassengerCount()).isEqualTo(2);
        assertThat(response.getProject().getId()).isEqualTo(12L);
        verify(reservations).save(any(TravelReservation.class));
    }

    @Test
    void updatesTravelAndReplacesPassengers() {
        TravelReservation current = reservation(1L, TravelStatus.PLANNED, employee(4L, "Ana"));
        when(reservations.findById(1L)).thenReturn(Optional.of(current));
        when(employees.findAllById(List.of(8L))).thenReturn(List.of(employee(8L, "Beto")));

        var response = service.update(1L, validRequest(TravelStatus.CONFIRMED, List.of(8L), null));

        assertThat(response.getEmployees()).extracting("id").containsExactly(8L);
        assertThat(response.getStatus()).isEqualTo(TravelStatus.CONFIRMED);
    }

    @Test
    void rejectsDuplicatePassengers() {
        assertThatThrownBy(() -> service.create(validRequest(TravelStatus.PLANNED, List.of(4L, 4L), null)))
                .isInstanceOf(BusinessConflictException.class);
    }

    @Test
    void rejectsArrivalBeforeDepartureAndEqualLocations() {
        TravelReservationRequest request = validRequest(TravelStatus.PLANNED, List.of(), null);
        request.setDestination("luanda");
        assertThatThrownBy(() -> service.create(request)).isInstanceOf(IllegalArgumentException.class);
        request.setDestination("Soyo");
        request.setArrivalDateTime(request.getDepartureDateTime().minusMinutes(1));
        assertThatThrownBy(() -> service.create(request)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsMissingProject() {
        when(projects.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.create(validRequest(TravelStatus.PLANNED, List.of(), 99L)))
                .isInstanceOf(ResourceNotFoundException.class).hasMessageContaining("Projecto");
    }

    @Test
    void preventsPassengerChangesOnCompletedTravelButKeepsIdempotency() {
        TravelReservation completed = reservation(1L, TravelStatus.COMPLETED, employee(4L, "Ana"));
        when(reservations.findById(1L)).thenReturn(Optional.of(completed));
        assertThat(service.addEmployee(1L, 4L).getPassengerCount()).isEqualTo(1);
        assertThatThrownBy(() -> service.addEmployee(1L, 8L)).isInstanceOf(BusinessConflictException.class);
    }

    @Test
    void filtersAndPaginatesTravelList() {
        var pageable = PageRequest.of(0, 10);
        when(reservations.findAll(any(Specification.class), eq(pageable)))
                .thenReturn(new PageImpl<>(List.of(reservation(1L, TravelStatus.CONFIRMED)), pageable, 1));
        var result = service.findAll(12L, 4L, TravelStatus.CONFIRMED, TripType.OUTBOUND,
                TransportType.FLIGHT, LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 30), "Soyo", pageable);
        assertThat(result.getTotalElements()).isEqualTo(1);
        verify(reservations).findAll(any(Specification.class), eq(pageable));
    }

    @Test
    void deleteUnlinksPassengersLegacyEmployeesAndShifts() {
        TravelReservation travel = reservation(1L, TravelStatus.PLANNED, employee(4L, "Ana"));
        Employee legacy = employee(9L, "Legacy"); legacy.setTravelReservation(travel);
        ShiftCalendar shift = new ShiftCalendar(); shift.setTravelReservation(travel);
        when(reservations.findById(1L)).thenReturn(Optional.of(travel));
        when(employees.findByTravelReservationId(1L)).thenReturn(List.of(legacy));
        when(shifts.findByTravelReservationId(1L)).thenReturn(List.of(shift));

        service.delete(1L);

        assertThat(travel.getEmployees()).isEmpty();
        assertThat(legacy.getTravelReservation()).isNull();
        assertThat(shift.getTravelReservation()).isNull();
        verify(reservations).delete(travel);
    }

    private TravelReservationRequest validRequest(TravelStatus status, List<Long> employeeIds, Long projectId) {
        TravelReservationRequest request = new TravelReservationRequest();
        request.setTripType(TripType.OUTBOUND); request.setOrigin("Luanda"); request.setDestination("Soyo");
        request.setDepartureDateTime(OffsetDateTime.parse("2026-11-15T08:30:00+01:00"));
        request.setArrivalDateTime(OffsetDateTime.parse("2026-11-15T10:00:00+01:00"));
        request.setTransportType(TransportType.FLIGHT); request.setStatus(status);
        request.setEmployeeIds(employeeIds); request.setProjectId(projectId);
        return request;
    }

    private Employee employee(long id, String name) {
        Employee employee = new Employee(); employee.setId(id); employee.setFullName(name); return employee;
    }

    private TravelReservation reservation(long id, TravelStatus status, Employee... passenger) {
        TravelReservation travel = new TravelReservation(); travel.setId(id); travel.setTripType(TripType.OUTBOUND);
        travel.setOrigin("Luanda"); travel.setDestination("Soyo"); travel.setStatus(status);
        travel.setTransportType(TransportType.FLIGHT);
        travel.setDepartureDateTime(OffsetDateTime.parse("2026-11-15T08:30:00+01:00"));
        travel.setEmployees(new LinkedHashSet<>(Arrays.asList(passenger))); return travel;
    }
}
