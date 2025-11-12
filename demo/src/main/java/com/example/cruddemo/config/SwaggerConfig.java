package com.example.cruddemo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API REST - Gestion des Catégories et Produits")
                        .version("1.0.0")
                        .description("API REST pour la gestion des catégories et des produits")
                        .contact(new Contact()
                                .name("Demo API")
                                .email("demo@example.com")));
    }
}

