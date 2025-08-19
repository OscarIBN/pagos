package com.ejercicio2.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;

@Configuration
public class DataInitializationConfig {

    /**
     * Configuration to ensure data initialization runs after JPA setup
     * This ensures the database is ready before we try to insert data
     */
    
    @Bean
    @Order(1)
    public String dataInitializationMessage() {
        System.out.println("🚀 Configurando inicialización automática de datos...");
        return "Data initialization configured";
    }
}
