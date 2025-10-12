package com.tl.hp.gateway.users;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.common.WithMockAuthAdminRole;
import com.tl.hp.gateway.common.WithMockAuthUserRole;
import com.tl.hp.gateway.features.users.UserRepository;
import com.tl.hp.gateway.features.users.dto.request.UpdateUserRequest;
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

import static com.tl.hp.gateway.common.ConstantURL.USER;

@ActiveProfiles(value = "test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(ContainersConfig.class)
@Sql(scripts = {"/sql/delete.sql",
        "/sql/users/insert-into-user.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
@Sql(scripts = "/sql/delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_CLASS)
public class UpdateUserControllerTest {
    @Autowired
    private WebTestClient testClient;
    @Autowired
    private UserRepository userRepository;

    @Test
    @WithMockAuthAdminRole
    void whenUpdateSuccess_1(){
        UpdateUserRequest request = UpdateUserRequest.builder()
                .username("user")
                .email("user_1@gmail.com")
                .nickname("user_1")
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.email").isEqualTo("user_1@gmail.com")
                .jsonPath("$.nickname").isEqualTo("user_1");
    }


    @Test
    @WithMockAuthUserRole
    void whenUpdateSuccess_2(){
        UpdateUserRequest request = UpdateUserRequest.builder()
                .username("user")
                .email("user_1@gmail.com")
                .nickname("user_1")
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.email").isEqualTo("user_1@gmail.com")
                .jsonPath("$.nickname").isEqualTo("user_1");
    }

    @Test
    @WithMockAuthUserRole
    void whenUnauthorized(){
        UpdateUserRequest request = UpdateUserRequest.builder()
                .username("admin")
                .email("user_1@gmail.com")
                .nickname("user_1")
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isUnauthorized();
    }

    @Test
    @WithMockAuthAdminRole
    void whenNotFound(){
        UpdateUserRequest request = UpdateUserRequest.builder()
                .username("user_1")
                .email("user_1@gmail.com")
                .nickname("user_1")
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isNotFound();
    }
}
