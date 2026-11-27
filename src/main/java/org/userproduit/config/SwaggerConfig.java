package org.userproduit.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().info(new Info()
                .title("API Gestion Utilisateur & Produit")
                .version("1.0")
                .description("API pédagogique de gestion des utilisateurs et des produits — Projet Spring Boot documenté avec springdoc-openapi et analysé par SonarQube.")
                .contact(new Contact()
                        .name("Équipe Projet")
                        .email("support@techshop.cm"))
                .license(new License()
                        .name("Apache 2.0")
                        .url("https://springdoc.org")));
    }
}
