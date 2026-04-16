package com.apirest.reservas.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API REST - Gestión de Reservas de Hotel")
                        .version("1.0.0")
                        .description("API para gestionar hoteles, clientes y reservas. Implementa operaciones CRUD básicas (GET, POST, PUT).")
                        .contact(new Contact()
                                .name("Laboratorio 2")
                                .url("https://github.com")
                                .email("info@api.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
