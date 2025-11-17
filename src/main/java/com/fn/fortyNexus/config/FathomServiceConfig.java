package com.fn.fortyNexus.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class FathomServiceConfig {

    // TODO: need to implement our own security

    @Value("${fathom-service.base-url}")
    private String baseUrl;
}
