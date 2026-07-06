package com.testangola.testangola.service;

import com.testangola.testangola.models.ShiftCalendar;
import com.testangola.testangola.repository.ShiftCalendarRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShiftCalendarService {

    private final ShiftCalendarRepository shiftCalendarRepository;

    public ShiftCalendarService(ShiftCalendarRepository shiftCalendarRepository) {
        this.shiftCalendarRepository = shiftCalendarRepository;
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
}
