package com.tl.hp.gateway.common.nextcloud;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class NextcloudClient {

    private final WebClient webClient;
    private final NextcloudProperties props;
    private final String basicAuthHeader;

    public NextcloudClient(NextcloudProperties props, WebClient.Builder builder) {
        this.props = props;
        this.webClient = builder.baseUrl(props.getBaseUrl()).build();
        String credentials = props.getUsername() + ":" + props.getAppPassword();
        this.basicAuthHeader = "Basic " + Base64.getEncoder().encodeToString(credentials.getBytes(StandardCharsets.UTF_8));
    }

    // Gọi OCS API (GET)
    public Mono<String> getOcs(String path) {
        // path ví dụ: /ocs/v2.php/cloud/users
        return webClient.get()
                .uri(path)
                .header("OCS-APIRequest", "true")
                .header(HttpHeaders.AUTHORIZATION, basicAuthHeader)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(String.class);
    }

    // POST với body JSON
    public Mono<String> postOcs(String path, Object body) {
        return webClient.post()
                .uri(path)
                .header("OCS-APIRequest", "true")
                .header(HttpHeaders.AUTHORIZATION, basicAuthHeader)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class);
    }

    // Gọi WebDAV (download) — trả raw bytes
    public Mono<byte[]> getWebDavBytes(String path) {
        return webClient.get()
                .uri(path)
                .header(HttpHeaders.AUTHORIZATION, basicAuthHeader)
                .retrieve()
                .bodyToMono(byte[].class);
    }
}