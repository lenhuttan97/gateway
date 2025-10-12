package com.tl.hp.gateway.security;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.features.security.dto.LoginAuthenticationRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.reactive.function.BodyInserters;

@ActiveProfiles(value = "test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(ContainersConfig.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Sql(scripts = {"/sql/delete.sql",
        "/sql/users/insert-into-user.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
@Sql(scripts = "/sql/delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_CLASS)
public class LoginAuthenticationControllerTest {
    @Autowired
    private WebTestClient testClient;


    @Test
    void whenLoginSuccess(){
        LoginAuthenticationRequest request = LoginAuthenticationRequest.builder()
                .username("admin")
                .password("admin")
                .build();

        testClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/login")
                        .build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.token").isNotEmpty()
                .jsonPath("$.username").isEqualTo("admin")
                .jsonPath("$.email").isEqualTo("admin@gmail.com");
    }


    @Test
    void whenLoginFail(){
        LoginAuthenticationRequest request = LoginAuthenticationRequest.builder()
                .username("admin")
                .password("")
                .build();

        testClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/login")
                        .build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isUnauthorized();
    }
}
