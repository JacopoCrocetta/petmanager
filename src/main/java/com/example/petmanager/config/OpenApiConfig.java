package com.example.petmanager.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI petApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Pet API")
                        .description("Simple Spring Boot REST API for managing pets")
                        .version("1.0.0"));
    }
}
