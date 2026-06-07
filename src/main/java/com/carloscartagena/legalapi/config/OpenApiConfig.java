package com.carloscartagena.legalapi.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de Swagger/OpenAPI 3.0 para documentación interactiva de la API.
 * Accesible en: http://localhost:8080/api/swagger-ui.html
 *
 * @author Carlos Cartagena Álvarez
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Legal API REST - Sistema de Gestión Legal",
                version = "1.0.0",
                description = "API REST para la gestión integral de documentos legales, contratos y consultas jurídicas. " +
                        "Desarrollada con Spring Boot 3.2 y autenticación JWT. " +
                        "Plataforma LegalTech diseñada para optimizar los procesos de bufetes de abogados.",
                contact = @Contact(
                        name = "Carlos Cartagena Álvarez",
                        email = "carlos.cartagena@legalapi.com",
                        url = "https://github.com/carloscartagena"
                ),
                license = @License(
                        name = "MIT License",
                        url = "https://opensource.org/licenses/MIT"
                )
        ),
        servers = {
                @Server(url = "http://localhost:8080/api", description = "Servidor de Desarrollo"),
                @Server(url = "https://legalapi.carloscartagena.com/api", description = "Servidor de Producción")
        },
        security = @SecurityRequirement(name = "Bearer Authentication")
)
@SecurityScheme(
        name = "Bearer Authentication",
        description = "Ingrese el token JWT obtenido en el endpoint de login",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
    // La configuración se realiza mediante anotaciones
}
