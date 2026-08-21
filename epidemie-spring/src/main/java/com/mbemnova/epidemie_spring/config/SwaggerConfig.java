package com.mbemnova.epidemie_spring.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Riposte à l'Épidémie - Cameroun")
                        .description("API pour la gestion des hôpitaux, patients et rendez-vous de dépistage.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("MbemNova")
                                .email("contact@mbemnova.cm")
                                .url("https://mbemnova.cm"))
                        .license(new License()
                                .name("Propriétaire - MbemNova")
                                .url("https://mbemnova.cm/license")));
    }
}
