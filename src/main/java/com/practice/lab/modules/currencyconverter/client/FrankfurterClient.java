package com.practice.lab.modules.currencyconverter.client;

import com.practice.lab.modules.currencyconverter.dto.v1.FrankfurterMetadataResponse;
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
}
