package com.mtb.booking_service.security;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@Configuration
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
@OpenAPIDefinition(
        info = @Info(
                title = "Movie Ticket Booking - Booking Service API",
                version = "v1.0",
                description = "Booking APIs for seat locking, booking confirmation, booking history and cancellation"
        ),
        security = @SecurityRequirement(name = "bearerAuth")
)
public class SwaggerConfig {
}
