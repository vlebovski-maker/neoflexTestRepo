package com.neoflex.calculator.exceptions;

public enum ErrorCode {
    PARAMETER_OF_REQUEST_IS_MISSING("Required параметр '%s' не указан"),
    PARAMETER_OF_REQUEST_IS_INCORRECT("Параметр '%s' указан некорректно"),
    PARAMETER_START_DATE_OR_END_DATE_IS_INCORRECT("Даты начала или концы отпуска указаны некорректно"),
    CALCULATE_IS_POSSIBLE_FOR_CURRENT_YEAR("Расчет отпускных возможен только на текущий год")
    ;

    private final String errorMessage;

    ErrorCode(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage(Object... args) {
        return String.format(errorMessage, args);
    }
}
