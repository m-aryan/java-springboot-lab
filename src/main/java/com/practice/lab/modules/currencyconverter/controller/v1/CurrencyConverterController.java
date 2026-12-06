package com.practice.lab.modules.currencyconverter.controller.v1;

import com.practice.lab.modules.currencyconverter.client.FrankfurterClient;
import com.practice.lab.modules.currencyconverter.dto.v1.CurrencyConversionRequest;
import com.practice.lab.modules.currencyconverter.dto.v1.CurrencyConversionResponse;
import com.practice.lab.modules.currencyconverter.dto.v1.FrankfurterMetadataResponse;
import com.practice.lab.modules.currencyconverter.service.v1.CurrencyConverterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/currency-converter")
public class CurrencyConverterController {

    private final FrankfurterClient frankfurterClient;
    private final CurrencyConverterService currencyConverterService;

    @PostMapping("/provider/metadata")
    public ResponseEntity<FrankfurterMetadataResponse> getProviderMetadata() {
        FrankfurterMetadataResponse response = currencyConverterService.getProviderMetadata();

        return ResponseEntity.ok(response);

    }

    @PostMapping("/convert")
    public ResponseEntity<CurrencyConversionResponse> convert(
            @Valid @RequestBody CurrencyConversionRequest request
    ) throws IllegalAccessException {
        CurrencyConversionResponse response = currencyConverterService.convert(request);

        return ResponseEntity.ok(response);
    }
}
