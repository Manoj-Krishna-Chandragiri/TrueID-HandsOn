package in.trueid.employeeapi.employeeapi.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI employeeManagementOpenAPI() {
        final String bearerScheme = "bearerAuth";
        final String basicScheme = "basicAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("Employee Management REST API")
                        .version("1.0")
                        .description("REST API for Employee, Attendance, Leave, and Payroll Management with RBAC"))
                .addSecurityItem(new SecurityRequirement()
                        .addList(bearerScheme)
                        .addList(basicScheme))
                .components(new Components()
                        .addSecuritySchemes(bearerScheme, new SecurityScheme()
                                .name(bearerScheme)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT"))
                        .addSecuritySchemes(basicScheme, new SecurityScheme()
                                .name(basicScheme)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("basic")));
    }
}