package com.practice.lab.modules.currencyconverter.client;

import com.practice.lab.modules.currencyconverter.dto.v1.FrankfurterMetadataResponse;
import com.practice.lab.modules.currencyconverter.dto.v1.FrankfurterRateResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class FrankfurterClient {
    private final RestClient restClient;

    public FrankfurterMetadataResponse getMetadata() {
        return restClient.get().uri("/").retrieve().body(FrankfurterMetadataResponse.class);
    }

    public FrankfurterRateResponse getRate(String base, String quote) {
        return restClient.get()
                .uri("/v2/rate/{base}/{quote}", base, quote)
                .retrieve()
                .body(FrankfurterRateResponse.class);
    }
}