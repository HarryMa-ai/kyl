package com.kyl.config;

import com.kyl.properties.SwaggerConfigProperties;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(SwaggerConfigProperties.class)
public class SwaggerConfig {

    @Autowired
    private SwaggerConfigProperties swaggerConfigProperties;

    @Bean
    public OpenAPI kylOpenAPI() {
        return new OpenAPI().info(new Info()
                .title(swaggerConfigProperties.getTitle())
                .description(swaggerConfigProperties.getDescription())
                .version("1.0")
                .contact(new Contact()
                        .name(swaggerConfigProperties.getContactName())
                        .url(swaggerConfigProperties.getContactUrl())
                        .email(swaggerConfigProperties.getContactEmail())));
    }
}
