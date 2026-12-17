
package com.apiadopcion.adopciones_api.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI adopcionesOpenAPI() {

        final String esquema = "Basic Authentication";

        return new OpenAPI()
                .info(new Info()
                        .title("API Adopciones")
                        .version("1.0.0")
                        .description(
                                "API REST para la gestión de mascotas, usuarios y adopciones."
                        )
                )
                .components(new Components()
                        .addSecuritySchemes(esquema,
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("basic")
                        )
                );
    }
}
