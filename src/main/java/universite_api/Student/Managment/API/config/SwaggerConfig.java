package universite_api.Student.Managment.API.config;

import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI universiteOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                .title("API Université")
                .description("API de gestion des étudiants")
                .version("1.0"));
    }
}