package tserkovnikov.com.aleksandr_tserkovnikov_Java_development.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.MonthDay;
import java.util.Set;

@Service
public class HolidayCalendarService {

    private static final Set<MonthDay> HOLIDAYS = Set.of(
            MonthDay.of(1, 1),   // Новый год
            MonthDay.of(1, 2),
            MonthDay.of(1, 3),
            MonthDay.of(1, 4),
            MonthDay.of(1, 5),
            MonthDay.of(1, 6),
            MonthDay.of(1, 7),
            MonthDay.of(1, 8),
            MonthDay.of(2, 23),  // 23 февраля
            MonthDay.of(3, 8),   // 8 марта
            MonthDay.of(5, 1),   // 1 мая
            MonthDay.of(5, 9),   // 9 мая
            MonthDay.of(6, 12),  // День России
            MonthDay.of(11, 4)   // День народного единства
    );

    public boolean isHoliday(LocalDate date) {
        return HOLIDAYS.contains(MonthDay.from(date));
    }
}
