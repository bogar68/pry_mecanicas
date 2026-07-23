package ec.com.turbocar.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI tallerOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Taller Mecanico API - Modulo Recepcion")
                        .description("Endpoints REST del modulo de recepcion: clientes, vehiculos, historial, agenda y ordenes de trabajo")
                        .version("v1.0.0"));
    }
}
