package com.tl.hp.gateway.config;

import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;


@Getter
@Configuration
public class UriConfiguration {
    private final String eWalletService = "http://localhost:8080";
}
