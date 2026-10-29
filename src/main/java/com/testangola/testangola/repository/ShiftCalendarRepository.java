package com.testangola.testangola.repository;

import com.testangola.testangola.models.ShiftCalendar;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDate;

public interface ShiftCalendarRepository extends JpaRepository<ShiftCalendar, Long> {
    List<ShiftCalendar> findByTravelReservationId(Long travelReservationId);
    boolean existsByEmployeeIdAndStartDayLessThanEqualAndEndDayGreaterThanEqual(
            Long employeeId, LocalDate endDay, LocalDate startDay);
}
