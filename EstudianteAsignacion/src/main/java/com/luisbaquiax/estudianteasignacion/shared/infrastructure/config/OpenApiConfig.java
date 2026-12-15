package com.luisbaquiax.estudianteasignacion.shared.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
    @Bean
    OpenAPI openAPI() {
        return new OpenAPI().info(new Info()
                .title("Inscripción de estudiantes")
                .version("1.0")
                .description("API de estudiantes y asignación de cursos"));
    }
}
