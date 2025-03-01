package com.tl.hp.gateway.config.route;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EWalletRouter {
    @Bean
    public RouteLocator eWalletRouter(RouteLocatorBuilder builder, RouteConfiguration uriConfiguration) {
        String httpUri = uriConfiguration.getEWalletService();

        return builder.routes()
                .route(p -> p
                        .path("/e-wallet/**")
                        .filters(f -> {
                            f.addRequestHeader("username", "username_1");
                            f.stripPrefix(1);
                            return f;
                        })

                        .uri(httpUri))
                .build();
    }
}
