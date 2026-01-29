package com.neoflex.calculator.service;

import com.neoflex.calculator.dto.VacationPayResponseDto;
import com.neoflex.calculator.exceptions.BadRequestException;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface CalculatorService {

    /**
     * Рассчитывает сумму отпускных.
     *
     * @param averageSalary средняя зарплата за 12 месяцев
     * @param vacationDays  количество дней отпуска; обязательный параметр
     * @param startDate     дата начала отпуска (опционально)
     * @param endDate       дата окончания отпуска (опционально)
     * @return DTO с рассчитанной суммой отпускных
     * @throws BadRequestException если период дат некорректен
     */
    VacationPayResponseDto calculate(BigDecimal averageSalary,
                                     Integer vacationDays,
                                     LocalDate startDate,
                                     LocalDate endDate);
}
