package com.practice.lab.modules.currencyconverter.service.v1;

import com.practice.lab.modules.currencyconverter.client.FrankfurterClient;
import com.practice.lab.modules.currencyconverter.dto.v1.CurrencyConversionRequest;
import com.practice.lab.modules.currencyconverter.dto.v1.CurrencyConversionResponse;
import com.practice.lab.modules.currencyconverter.dto.v1.FrankfurterMetadataResponse;
import com.practice.lab.modules.currencyconverter.dto.v1.FrankfurterRateResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class CurrencyConverterService {
    private final FrankfurterClient frankfurterClient;

    public FrankfurterMetadataResponse getProviderMetadata() {
        return frankfurterClient.getMetadata();
    }

    public CurrencyConversionResponse convert(
            CurrencyConversionRequest request
    ) throws IllegalAccessException {

        // Normalize the currency codes
        String base = request.base().trim().toUpperCase(Locale.ROOT);
        String quote = request.quote().trim().toLowerCase(Locale.ROOT);

        // Fetch the exchange rate
        FrankfurterRateResponse rateResponse = frankfurterClient.getRate(base, quote);

        if (rateResponse == null || rateResponse.rate() == null) {
            throw new IllegalAccessException(
                    "Frankfurter returned an invalid exchange rate"
            );
        }


        // Calculate the converted amount
        BigDecimal convertedAmount = request.amount().multiply(rateResponse.rate());

        // Return conversion response
        int scale = getCurrencyScale(quote);
        convertedAmount = convertedAmount.setScale(
                scale,
                RoundingMode.HALF_UP
        );

        return new CurrencyConversionResponse(
                base,
                quote,
                request.amount(),
                rateResponse.rate(),
                convertedAmount,
                rateResponse.date()
        );
    }

    private int getCurrencyScale(String currencyCode) {
        try {
            int scale = Currency.getInstance(currencyCode).getDefaultFractionDigits();
            return scale >= 0 ? scale : 2;

        } catch (IllegalArgumentException exception) {
            return 2;
        }
    }
}


