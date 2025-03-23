package com.tl.hp.gateway.config.route;

import lombok.Getter;
import org.springframework.context.annotation.Configuration;


@Getter
@Configuration
public class RouteConfiguration {
    private final String eWalletService = "http://e-wallet-app:8081";
}
