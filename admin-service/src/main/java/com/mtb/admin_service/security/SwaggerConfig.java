package com.mtb.admin_service.security;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
@OpenAPIDefinition(
        info = @Info(
                title = "Movie Ticket Booking - Admin Service API",
                version = "v1.0",
                description = "Admin APIs for managing movies, theatres, showtimes and seats"
        ),
        security = @SecurityRequirement(name = "bearerAuth")
)
public class SwaggerConfig {
}
