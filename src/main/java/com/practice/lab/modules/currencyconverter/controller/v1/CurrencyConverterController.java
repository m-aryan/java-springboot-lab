package com.practice.lab.modules.currencyconverter.controller.v1;

import com.practice.lab.modules.currencyconverter.dto.v1.FrankfurterMetadataResponse;
import com.practice.lab.modules.currencyconverter.service.v1.CurrencyConverterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/currency-converter")
public class CurrencyConverterController {

    private final CurrencyConverterService currencyConverterService;

    @PostMapping("/provider/metadata")
    public ResponseEntity<FrankfurterMetadataResponse> getProviderMetadata() {
        FrankfurterMetadataResponse response = currencyConverterService.getProviderMetadata();

        return ResponseEntity.ok(response);

    }
}
