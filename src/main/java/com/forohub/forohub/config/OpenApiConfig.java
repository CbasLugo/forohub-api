package com.forohub.forohub.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI foroHubOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Foro Hub API")
                        .description("API REST para gestión de tópicos con autenticación JWT")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Sebastian")
                                .email("tu-email@ejemplo.com"))
                        .license(new License()
                                .name("Uso académico")))
                .externalDocs(new ExternalDocumentation()
                        .description("Repositorio del proyecto"));
    }
}