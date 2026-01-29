package com.neoflex.calculator.configurations;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@Configuration
@ConfigurationProperties(value = "calculator")
public class CalculatorProperties {
    private Set<String> weekends;
    private BigDecimal averageDays;
    private RoundingMode roundingMode;
    private Integer roundingScale;

    private Set<LocalDate> weekendsCache;

    @PostConstruct
    void init() {
        int yearNow = LocalDate.now().getYear();
        this.weekendsCache = weekends == null
                ? Set.of()
                : weekends
                .stream()
                .map(LocalDate::parse)
                .map(date -> actualizeYear(date, yearNow))
                .collect(Collectors.toUnmodifiableSet());
    }

    public Set<LocalDate> getWeekendsAsDates() {
        return weekendsCache;
    }

    private LocalDate actualizeYear(LocalDate date, int yearNow) {
        if (date.getYear() != yearNow) {
            date = LocalDate.of(yearNow, date.getMonth(), date.getDayOfMonth());
        }

        return date;
    }
}
