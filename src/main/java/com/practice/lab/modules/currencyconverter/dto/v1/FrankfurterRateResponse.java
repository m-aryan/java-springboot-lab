package com.practice.lab.modules.currencyconverter.dto.v1;

import java.math.BigDecimal;
import java.time.LocalDate;

public record FrankfurterRateResponse(
        LocalDate date,
        String base,
        String quote,
        BigDecimal rate
) {
}
