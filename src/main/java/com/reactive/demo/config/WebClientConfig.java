package com.reactive.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${doctor.service.url:http://localhost:8082}")
    private String doctorServiceUrl;

    @Value("${appointment.service.url:http://localhost:8083}")
    private String appointmentServiceUrl;

    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }

    @Bean
    public WebClient doctorWebClient(){
        return WebClient.builder()
                .baseUrl(doctorServiceUrl)
                .build();
    }

    @Bean
    public WebClient appointmentWebClient(){
        return WebClient.builder()
                .baseUrl(appointmentServiceUrl)
                .build();
    }
}
