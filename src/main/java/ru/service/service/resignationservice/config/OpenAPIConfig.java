package ru.service.service.resignationservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {
    @Bean
    public GroupedOpenApi userServiceApi() {
        return GroupedOpenApi.builder()
                .group("resignation-service")
                .pathsToMatch("/**")
                .build();
    }

    @Bean
    public OpenAPI customOpenApi(@Value("${spring.application.name}") String appName,
                                 @Value("${spring.application.version}") String appVersion) {
        return new OpenAPI().info(
                new Info()
                        .title(appName)
                        .version(appVersion)
                        .description("Open API Documentation for ResignationService"));
    }

}
