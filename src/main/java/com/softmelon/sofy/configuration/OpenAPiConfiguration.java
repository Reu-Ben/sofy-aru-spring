package com.softmelon.sofy.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class OpenAPiConfiguration {

	final String securitySchemeName = "bearerAuth";

	@Bean
	public OpenAPI customizeOpenAPI() {
		return new OpenAPI().addSecurityItem(new SecurityRequirement().addList(securitySchemeName)).components(
				new Components().addSecuritySchemes(securitySchemeName, new SecurityScheme().name(securitySchemeName)
						.type(SecurityScheme.Type.HTTP).scheme("Bearer ").bearerFormat("JWT")));
	}
}
