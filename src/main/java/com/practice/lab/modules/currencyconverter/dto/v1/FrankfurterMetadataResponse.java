package com.practice.lab.modules.currencyconverter.dto.v1;

import java.util.Map;

public record FrankfurterMetadataResponse(
        String name,
        Map<String, ApiVersionInfo> versions,
        String docs,
        String source
) {
    public record ApiVersionInfo(
            String base,
            String openapi,
            String status
    ) {}
}
