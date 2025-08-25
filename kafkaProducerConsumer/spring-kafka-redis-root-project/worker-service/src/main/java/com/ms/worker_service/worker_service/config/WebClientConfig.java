package com.ms.worker_service.worker_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${mediastack.uri}")
    private String apiUrl;

    @Bean
    public WebClient webClient(){
        return WebClient.create(apiUrl);
    }
}

