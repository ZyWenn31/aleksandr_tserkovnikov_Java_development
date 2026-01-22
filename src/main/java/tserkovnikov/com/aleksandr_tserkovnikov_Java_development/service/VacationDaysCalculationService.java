package tserkovnikov.com.aleksandr_tserkovnikov_Java_development.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class VacationDaysCalculationService {

    private final HolidayCalendarService holidayCalendarService;

    public VacationDaysCalculationService(HolidayCalendarService holidayCalendarService) {
        this.holidayCalendarService = holidayCalendarService;
    }

    public long calculateVacationDays(LocalDate startVacationDate, LocalDate endVacationDate) {
        return startVacationDate.datesUntil(endVacationDate.plusDays(1))
                .filter(date -> !holidayCalendarService.isHoliday(date))
                .count();
    }
}
