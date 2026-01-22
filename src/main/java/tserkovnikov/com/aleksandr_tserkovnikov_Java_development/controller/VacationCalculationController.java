package tserkovnikov.com.aleksandr_tserkovnikov_Java_development.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tserkovnikov.com.aleksandr_tserkovnikov_Java_development.dto.VacationRequest;
import tserkovnikov.com.aleksandr_tserkovnikov_Java_development.dto.VacationResponse;
import tserkovnikov.com.aleksandr_tserkovnikov_Java_development.service.VacationCalculationService;


@RestController
@RequestMapping("/calculate")
public class VacationCalculationController {

    private final VacationCalculationService vacationCalculationService;

    public VacationCalculationController(VacationCalculationService vacationCalculationService) {
        this.vacationCalculationService = vacationCalculationService;
    }

    @GetMapping
    public VacationResponse calculateVacationPay(@Valid VacationRequest vacationRequest) {
        return vacationCalculationService.calculate(vacationRequest);
    }
}
