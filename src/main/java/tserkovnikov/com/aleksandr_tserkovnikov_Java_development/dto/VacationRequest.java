package tserkovnikov.com.aleksandr_tserkovnikov_Java_development.dto;

import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public class VacationRequest {

    @Positive
    private BigDecimal averageSalary;

    @Positive
    private Integer vacationDays;

    private LocalDate startVacationDate;
    private LocalDate endVacationDate;

    public VacationRequest() {
    }

    public VacationRequest(BigDecimal averageSalary, int vacationDays) {
        this.averageSalary = averageSalary;
        this.vacationDays = vacationDays;
    }

    public BigDecimal getAverageSalary() {
        return averageSalary;
    }

    public void setAverageSalary(BigDecimal averageSalary) {
        this.averageSalary = averageSalary;
    }

    public Integer getVacationDays() {
        return vacationDays;
    }

    public void setVacationDays(Integer vacationDays) {
        this.vacationDays = vacationDays;
    }

    public LocalDate getStartVacationDate() {
        return startVacationDate;
    }

    public void setStartVacationDate(LocalDate startVacationDate) {
        this.startVacationDate = startVacationDate;
    }

    public LocalDate getEndVacationDate() {
        return endVacationDate;
    }

    public void setEndVacationDate(LocalDate endVacationDate) {
        this.endVacationDate = endVacationDate;
    }
}
