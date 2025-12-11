package com.webclient.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient.Builder webClientBuilder(@Value("${spring.codec.max-in-memory-size}") String maxInMemorySize) {

        int maxMemoryBytes = parseMemorySizeToBytes(maxInMemorySize);
        
        ExchangeStrategies exchangeStrategies = ExchangeStrategies.builder()
                .codecs(configurer -> 
                    configurer.defaultCodecs()
                    .maxInMemorySize(maxMemoryBytes))
                .build();

        
        return WebClient.builder()
                .exchangeStrategies(exchangeStrategies);
    }

    private int parseMemorySizeToBytes(String size) {
        size = size.toUpperCase().trim();
        if (size.endsWith("MB")) {
            return Integer.parseInt(size.replace("MB", "").trim()) * 1024 * 1024;
        } else if (size.endsWith("KB")) {
            return Integer.parseInt(size.replace("KB", "").trim()) * 1024;
        } else if (size.endsWith("B")) {
            return Integer.parseInt(size.replace("B", "").trim());
        } else {
            throw new IllegalArgumentException("Invalid memory size format: " + size);
        }
    }
}
