package com.practice.lab.modules.currencyconverter.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class FrankfurterConfig {

    @Bean
    public RestClient frankfurterRestClient(
            RestClient.Builder builder,
            @Value("${frankfurter.base-url}") String baseUrl
    ) {
        return builder.baseUrl(baseUrl).build();
    }
}
