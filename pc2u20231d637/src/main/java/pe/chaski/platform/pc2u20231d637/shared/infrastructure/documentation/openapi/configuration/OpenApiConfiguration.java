package pe.chaski.platform.pc2u20231d637.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI configuration for Swagger UI documentation.
 * Accessible at http://localhost:8095/swagger-ui.html
 *
 * @author Tu Nombre Completo
 */
@Configuration
public class OpenApiConfiguration {

    @Bean
    public OpenAPI chaskiAirlinesPlatformOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Chaski Airlines Platform API")
                        .description("RESTful API for Chaski Airlines check-in process management. " +
                                "This API provides endpoints for flight check-in operations.")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Tu Nombre Completo")
                                .email("tu.email@upc.edu.pe"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
