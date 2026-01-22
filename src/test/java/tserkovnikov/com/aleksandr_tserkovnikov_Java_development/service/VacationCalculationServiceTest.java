package tserkovnikov.com.aleksandr_tserkovnikov_Java_development.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tserkovnikov.com.aleksandr_tserkovnikov_Java_development.dto.VacationRequest;
import tserkovnikov.com.aleksandr_tserkovnikov_Java_development.dto.VacationResponse;
import tserkovnikov.com.aleksandr_tserkovnikov_Java_development.exception.InvalidVacationRequestException;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VacationCalculationServiceTest {

    @Mock
    private VacationDaysCalculationService vacationDaysCalculationService;

    @InjectMocks
    private VacationCalculationService service;

    @Test
    void shouldCalculateVacationPayByDays() {
        VacationRequest request = new VacationRequest(BigDecimal.valueOf(60000), 14);

        VacationResponse response = service.calculate(request);

        assertEquals(28668.94, response.getVacationPay());
    }

    @Test
    void shouldCalculateVacationPayByDates() {
        VacationRequest request = new VacationRequest();
        request.setAverageSalary(BigDecimal.valueOf(60000));
        request.setStartVacationDate(LocalDate.of(2026, 5, 1));
        request.setEndVacationDate(LocalDate.of(2026, 5, 14));

        when(vacationDaysCalculationService.calculateVacationDays(
                request.getStartVacationDate(),
                request.getEndVacationDate()
        )).thenReturn(12L);

        VacationResponse response = service.calculate(request);

        assertEquals(24573.38, response.getVacationPay());
    }

    @Test
    void shouldThrowExceptionWhenRequestIsNull() {
        assertThrows(
                InvalidVacationRequestException.class,
                () -> service.calculate(null)
        );
    }

    @Test
    void shouldThrowExceptionWhenSalaryIsNegative() {
        VacationRequest request = new VacationRequest();
        request.setAverageSalary(BigDecimal.valueOf(-1000));
        request.setVacationDays(10);

        assertThrows(
                InvalidVacationRequestException.class,
                () -> service.calculate(request)
        );
    }

    @Test
    void shouldThrowExceptionWhenStartDateAfterEndDate() {
        VacationRequest request = new VacationRequest();
        request.setAverageSalary(BigDecimal.valueOf(50000));
        request.setStartVacationDate(LocalDate.of(2026, 6, 10));
        request.setEndVacationDate(LocalDate.of(2026, 6, 1));

        assertThrows(
                InvalidVacationRequestException.class,
                () -> service.calculate(request)
        );
    }

    @Test
    void  shouldThrowExceptionWhenEndDateAndVacationDaysIsNull() {
        VacationRequest request = new VacationRequest();
        request.setAverageSalary(BigDecimal.valueOf(50000));
        request.setVacationDays(null);
        request.setStartVacationDate(LocalDate.of(2026, 6, 10));
        request.setEndVacationDate(null);

        assertThrows(
                InvalidVacationRequestException.class,
                () -> service.calculate(request)
        );
    }

    @Test
    void shouldThrowExceptionWhenStartDateAndVacationDaysIsNull() {
        VacationRequest request = new VacationRequest();
        request.setAverageSalary(BigDecimal.valueOf(50000));
        request.setVacationDays(null);
        request.setStartVacationDate(null);
        request.setEndVacationDate(LocalDate.of(2026, 6, 10));

        assertThrows(
                InvalidVacationRequestException.class,
                () -> service.calculate(request)
        );
    }
}