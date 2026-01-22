package tserkovnikov.com.aleksandr_tserkovnikov_Java_development.service;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class HolidayCalendarServiceTest {

    private final HolidayCalendarService service = new HolidayCalendarService();

    @Test
    void shouldReturnTrueForHoliday() {
        LocalDate mayFirst = LocalDate.of(2026, 5, 1);

        assertTrue(service.isHoliday(mayFirst));
    }

    @Test
    void shouldReturnFalseForNonHoliday() {
        LocalDate regularDay = LocalDate.of(2026, 5, 5);

        assertFalse(service.isHoliday(regularDay));
    }
}