package com.tl.hp.gateway.config.route;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoutesConfig {
    private final String URL_eWallet = "lb://ewallet";
    private final String URL_auth = "lb://gateway";

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("e_wallet_service", r -> r.path("/e-wallet/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri(URL_eWallet))

                .route("auth_service", r -> r.path("/auth/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri(URL_auth))

                .build();
    }
}
