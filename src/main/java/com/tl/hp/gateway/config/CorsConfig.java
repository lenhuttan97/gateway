package com.tl.hp.gateway.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.config.CorsRegistry;
import org.springframework.web.reactive.config.WebFluxConfigurer;

//
//@Configuration
//public class CorsConfig {
//    @Bean
//    public CorsConfigurationSource corsConfigurationSource() {
//        CorsConfiguration configuration = new CorsConfiguration();
//
//        configuration.setAllowedOriginPatterns(List.of("*"));
//        configuration.setAllowedMethods(List.of("*"));
//        configuration.setAllowedHeaders(List.of("*"));
//        configuration.setAllowCredentials(true);
//
//        configuration.setMaxAge(3600L);
//
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**", configuration);
//
//        return source;
//    }
//}
@Configuration
public class CorsConfig implements WebFluxConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Áp dụng cho mọi endpoint
                .allowedOriginPatterns("http://localhost:*", "http://192.168.0.2:8080") // Chỉ định rõ Origin của Client
                .allowedMethods("*") // Cho phép tất cả các phương thức (GET, POST, OPTIONS, v.v.)
                .allowedHeaders("*") // Cho phép tất cả các Headers
                .allowCredentials(true) // Cho phép Cookie/Authorization Header
                .maxAge(3600); // Tùy chọn: Cache preflight request trong 1 giờ
    }
}
