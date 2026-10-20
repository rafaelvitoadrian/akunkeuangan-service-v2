package com.vito.akunkeuangan.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springdoc.core.customizers.OpenApiCustomiser;
import java.util.Collections;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenApiCustomiser anonymousLoginDocumentation() {
        return api -> {
            for (String path : new String[]{"/api/v1/user/login", "/api/v1/user/loginv2"}) {
                if (api.getPaths() != null && api.getPaths().get(path) != null
                        && api.getPaths().get(path).getPost() != null) {
                    api.getPaths().get(path).getPost().setSecurity(Collections.emptyList());
                }
            }
        };
    }

    @Bean
    public OpenAPI akunKeuanganOpenApi() {
        return new OpenAPI()
                .info(new Info().title("AkunKeuangan API").version("v2")
                        .description("Login melalui POST /api/v1/user/loginv2 dengan parameter email dan password. "
                                + "Salin token ke Authorize. User dan profile individual dapat dibuat dalam satu request."))
                .components(new Components().addSecuritySchemes("bearerAuth",
                        new SecurityScheme().type(SecurityScheme.Type.HTTP)
                                .scheme("bearer").bearerFormat("JWT")))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
    }
}
