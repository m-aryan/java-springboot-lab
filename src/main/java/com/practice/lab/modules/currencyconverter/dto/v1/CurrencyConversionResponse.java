package com.practice.lab.modules.currencyconverter.dto.v1;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CurrencyConversionResponse(
        String base,
        String quote,
        BigDecimal amount,
        BigDecimal rate,
        BigDecimal convertedAmount,
        LocalDate rateDate
) {
}
