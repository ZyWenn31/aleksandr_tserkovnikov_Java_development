package tserkovnikov.com.aleksandr_tserkovnikov_Java_development.service;

import org.springframework.stereotype.Service;
import tserkovnikov.com.aleksandr_tserkovnikov_Java_development.dto.VacationRequest;
import tserkovnikov.com.aleksandr_tserkovnikov_Java_development.dto.VacationResponse;
import tserkovnikov.com.aleksandr_tserkovnikov_Java_development.exception.InvalidVacationRequestException;

import java.math.BigDecimal;
import java.math.RoundingMode;


@Service
public class VacationCalculationService {

    private final VacationDaysCalculationService vacationDaysCalculationService;

    public VacationCalculationService(VacationDaysCalculationService vacationDaysCalculationService) {
        this.vacationDaysCalculationService = vacationDaysCalculationService;
    }

    public VacationResponse calculate(VacationRequest vacationRequest) {
        long vacationDays;

        searchExceptionInVacationRequest(vacationRequest);

        double averageDaySalary = vacationRequest.getAverageSalary().doubleValue() / 29.3;


        if (vacationRequest.getVacationDays() == null){
            vacationDays =
                    vacationDaysCalculationService
                            .calculateVacationDays(
                                    vacationRequest.getStartVacationDate(),
                                    vacationRequest.getEndVacationDate());
        } else {
            vacationDays = vacationRequest.getVacationDays();
        }

        double vacationPay = BigDecimal.valueOf(averageDaySalary * vacationDays)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
        return new VacationResponse(vacationPay);
    }

    private void searchExceptionInVacationRequest(VacationRequest vacationRequest) {
        if (vacationRequest == null) {
            throw new InvalidVacationRequestException("Request parameters must not be null");
        }

        if (vacationRequest.getAverageSalary() == null){
            throw new InvalidVacationRequestException("Average salary must not be null");
        }

        if (vacationRequest.getAverageSalary().doubleValue() <= 0){
            throw new InvalidVacationRequestException("Average salary must be greater than 0");
        }

        if (vacationRequest.getVacationDays() == null
                && (vacationRequest.getEndVacationDate() == null || vacationRequest.getStartVacationDate() == null)) {
            throw new InvalidVacationRequestException("Start date and end date must be provided");
        }

        if (vacationRequest.getVacationDays() != null
                && vacationRequest.getVacationDays() <= 0) {
            throw new InvalidVacationRequestException("Vacation days must be greater than 0");
        }

        if (vacationRequest.getVacationDays() == null
            && (vacationRequest.getStartVacationDate().isAfter(vacationRequest.getEndVacationDate()))) {
            throw new InvalidVacationRequestException("End date must be after start date");
        }
    }
}
