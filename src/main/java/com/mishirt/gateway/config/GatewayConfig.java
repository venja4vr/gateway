package com.mishirt.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    // Configuración programática opcional de rutas
    // Ahora solo definimos una ruta /fallback por si se quiere usar
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("fallback", r -> r
                        .path("/fallback")
                        .uri("forward:/fallback"))
                .build();
    }
}
