package com.tl.hp.gateway.config;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;


@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class CorsConfig implements WebFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        ServerHttpResponse response = exchange.getResponse();
        HttpHeaders headers = response.getHeaders();

        // --- Mấu chốt: XÓA SẠCH các header CORS đã bị trùng lặp ---
        headers.remove(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN);
        // Xóa các header CORS khác nếu cần thiết (ví dụ: ACCESS_CONTROL_ALLOW_METHODS)

        String origin = exchange.getRequest().getHeaders().getFirst(HttpHeaders.ORIGIN);

        if (origin != null) {
            // 1. Thiết lập Origin động (Giải pháp cho allowedOrigins * + allowCredentials true)
            headers.add(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, origin);

            // 2. Thiết lập Credentials (BẮT BUỘC)
            headers.add(HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS, "true");

            // 3. Thiết lập các header khác (Nếu cần)
            headers.add(HttpHeaders.ACCESS_CONTROL_ALLOW_METHODS, "GET, POST, PUT, DELETE, OPTIONS");
            headers.add(HttpHeaders.ACCESS_CONTROL_ALLOW_HEADERS, "Authorization, Content-Type, Accept");
            headers.add(HttpHeaders.ACCESS_CONTROL_MAX_AGE, "3600");
        }

        // Xử lý Preflight Request (OPTIONS)
        if (exchange.getRequest().getMethod() == HttpMethod.OPTIONS) {
            response.setStatusCode(HttpStatus.OK);
            return Mono.empty();
        }

        return chain.filter(exchange);
    }
}
