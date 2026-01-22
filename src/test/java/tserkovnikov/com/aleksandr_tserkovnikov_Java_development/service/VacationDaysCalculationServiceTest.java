package tserkovnikov.com.aleksandr_tserkovnikov_Java_development.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VacationDaysCalculationServiceTest {

    @Mock
    private HolidayCalendarService holidayCalendarService;

    @InjectMocks
    private VacationDaysCalculationService service;

    @Test
    void shouldExcludeHolidaysButIncludeWeekends() {
        LocalDate start = LocalDate.of(2026, 5, 1);
        LocalDate end = LocalDate.of(2026, 5, 3);

        when(holidayCalendarService.isHoliday(LocalDate.of(2026, 5, 1)))
                .thenReturn(true);
        when(holidayCalendarService.isHoliday(LocalDate.of(2026, 5, 2)))
                .thenReturn(false);
        when(holidayCalendarService.isHoliday(LocalDate.of(2026, 5, 3)))
                .thenReturn(false);

        long days = service.calculateVacationDays(start, end);

        assertEquals(2, days);
    }
}