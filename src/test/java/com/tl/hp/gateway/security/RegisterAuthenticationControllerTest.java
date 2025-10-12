package com.tl.hp.gateway.security;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.features.security.dto.RegisterAuthenticationRequest;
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
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(ContainersConfig.class)
@Sql(scripts = {"/sql/delete.sql",
        "/sql/users/insert-into-user.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
@Sql(scripts = "/sql/delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_CLASS)
public class RegisterAuthenticationControllerTest {
    @Autowired
    private WebTestClient testClient;

    @Test
    void whenRegisterSuccess(){
        RegisterAuthenticationRequest request = RegisterAuthenticationRequest.builder()
                .username("user_1")
                .password("user_1")
                .email("user_1@gmail.com")
                .nickname("user_1")
                .build();

        testClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/register")
                        .build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.username").isEqualTo("user_1")
                .jsonPath("$.email").isEqualTo("user_1@gmail.com")
                .jsonPath("$.token").isNotEmpty();
    }


    @Test
    void whenRegisterFail(){
        RegisterAuthenticationRequest  request = RegisterAuthenticationRequest.builder()
                .username("user")
                .password("user_1")
                .email("user_1@gmail.com")
                .nickname("user_1")
                .build();

        testClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/register")
                        .build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isBadRequest();
    }
}
