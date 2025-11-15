package com.tl.hp.gateway.common.nextcloud;

import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Slf4j
@Data
@Component
@ConfigurationProperties(prefix = "nextcloud")
public class NextcloudProperties {
    private String baseUrl;
    private String username;
    private String appPassword;
    private WebClient webClient;

    @PostConstruct
    public void init(){
        String credentials = username + ":" + appPassword;
        String basicAuthHeader = "Basic " + Base64.getEncoder().encodeToString(credentials.getBytes(StandardCharsets.UTF_8));
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader(HttpHeaders.AUTHORIZATION, basicAuthHeader)
                .defaultHeader("OCS-APIRequest", "true")
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }
}