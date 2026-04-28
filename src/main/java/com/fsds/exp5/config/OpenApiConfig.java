package com.fsds.exp5.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI experiment5OpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Experiment 5 — Student REST API")
                        .version("1.0")
                        .description(
                                "Layered architecture (Controller → Service → Repository), CRUD, "
                                        + "Bean Validation, global exception handling, and H2 in-memory persistence.")
                        .license(new License().name("Educational use")));
    }
}
