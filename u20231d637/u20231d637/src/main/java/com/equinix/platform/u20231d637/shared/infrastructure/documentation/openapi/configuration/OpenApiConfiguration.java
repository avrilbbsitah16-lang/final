package com.equinix.platform.u20231d637.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI Configuration.
 * <p>Configures the OpenAPI documentation for the Equinix Platform API.</p>
 *
 * @author [Tu Nombre Completo]
 */
@Configuration
public class OpenApiConfiguration {

    @Value("${spring.application.name}")
    String applicationName;

    @Value("${documentation.application.description}")
    String applicationDescription;

    @Value("${documentation.application.version}")
    String applicationVersion;

    /**
     * Configures the OpenAPI specification for the platform.
     *
     * @return the configured {@link OpenAPI} instance
     */
    @Bean
    public OpenAPI equinixPlatformOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title(this.applicationName)
                        .description(this.applicationDescription)
                        .version(this.applicationVersion)
                        .license(new License().name("Apache 2.0")
                                .url("https://springdoc.org")))
                .externalDocs(new ExternalDocumentation()
                        .description("Equinix DCMonitor Elite Documentation")
                        .url("https://www.equinix.com/"));
    }
}
