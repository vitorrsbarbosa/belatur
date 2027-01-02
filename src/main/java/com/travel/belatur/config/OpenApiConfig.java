package com.travel.belatur.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI apiConfig() {
        return new OpenAPI().info(new Info().title("API de Passeios").version("0.1")
                .description("Lista de métodos utilizados no sistema de gerenciamento de passeios."));
    }
}
