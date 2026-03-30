package com.smartdocs.config;
 
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
 
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
 
@Profile("!prod")
@OpenAPIDefinition(info = @Info(
		contact = @Contact(
				name = "Smartdocs",
				email = "",
				url = "https://www.smartdocs.ai/"),
		description = "OpenApi documentation",
		title = "Smartdocs API documentation",
		version = "6.9.4",
		license = @io.swagger.v3.oas.annotations.info.License (
				name = "Apache 2.0",
				url = "http://springdoc.org"),
		termsOfService = ""),
security = @SecurityRequirement(name = "bearerAuth"))
@SecurityScheme(
		name = "bearerAuth",
		description = "JWT auth description",
		scheme = "bearer",
		type = SecuritySchemeType.HTTP,
		bearerFormat = "JWT",
		in = SecuritySchemeIn.HEADER)
 
@Configuration
public class OpenApiConfig {
 
}
 