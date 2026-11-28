package com.practice.lab.modules.currencyconverter.service.v1;

import com.practice.lab.modules.currencyconverter.client.FrankfurterClient;
import com.practice.lab.modules.currencyconverter.dto.v1.FrankfurterMetadataResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CurrencyConverterService {
    private final FrankfurterClient frankfurterClient;

    public FrankfurterMetadataResponse getProviderMetadata() {
        return frankfurterClient.getMetadata();
    }
    
}
