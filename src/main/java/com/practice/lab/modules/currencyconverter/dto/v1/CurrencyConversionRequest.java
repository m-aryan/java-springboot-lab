package com.practice.lab.modules.currencyconverter.dto.v1;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CurrencyConversionRequest(

        @NotNull(message = "Base currency is required")
        @Pattern(
                regexp = "(?i)^[A-Z]{3}$",
                message = "Base Currency must contain exactly 3 letters"
        )
        String base,

        @NotNull(message = "Quote Currency is required")
        @Pattern(
                regexp = "(?i)^[A-Z]{3}$",
                message = "Quote Currency must contain exactly 3 letters"
        )
        String quote,

        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be greater than zero")
        BigDecimal amount
) {
}
