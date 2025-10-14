package com.tl.hp.gateway.config.route;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoutesConfig {
    @Value("${route.url.eWallet}")
    private String URL_eWallet;
    @Value("${route.url.auth}")
    private String URL_auth;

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
