package org.ecommercapp.traveldestinationplanner.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    @Bean
    public WebClient restCountriesClient() {
        return WebClient.builder()
                .baseUrl("https://restcountries.com/v3.1")
                .build();
    }
}