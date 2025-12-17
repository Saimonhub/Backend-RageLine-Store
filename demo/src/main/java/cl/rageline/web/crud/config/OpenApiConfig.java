package cl.rageline.web.crud.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                // 1. Información General de la API
                .info(new Info()
                        .title("🏎️ RageLine MotorSport API")
                        .version("1.0")
                        .description(
                                "Documentación oficial del backend de RageLine. Aquí puedes probar todos los endpoints.")
                        .contact(new Contact()
                                .name("Soporte RageLine")
                                .email("admin@rageline.cl")
                                .url("https://rageline.cl"))
                        .license(new License().name("Apache 2.0").url("http://springdoc.org")))

                // 2. Configuración de Seguridad (JWT) - El Candadito 🔒
                .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
                .components(new Components()
                        .addSecuritySchemes("Bearer Authentication", createSecurityScheme()));
    }

    private SecurityScheme createSecurityScheme() {
        return new SecurityScheme()
                .name("Bearer Authentication")
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT");
    }
}