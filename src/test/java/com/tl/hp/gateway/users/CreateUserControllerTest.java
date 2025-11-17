package com.tl.hp.gateway.users;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.common.WithMockAuthAdminRole;
import com.tl.hp.gateway.common.enums.UserRole;
import com.tl.hp.gateway.features.users.UserRepository;
import com.tl.hp.gateway.features.users.dto.request.CreateUserRequest;
import com.tl.hp.gateway.features.users.user_info.UserInfoRepository;
import org.junit.jupiter.api.Assertions;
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

import java.util.List;

import static com.tl.hp.gateway.common.ConstantURL.USER;

@ActiveProfiles(value = "test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(ContainersConfig.class)
@Sql(scripts = {"/sql/delete.sql",
        "/sql/users/insert-into-user.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
@Sql(scripts = "/sql/delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_CLASS)
public class CreateUserControllerTest {
    @Autowired
    private WebTestClient testClient;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserInfoRepository userInfoRepository;

    @Test
    @WithMockAuthAdminRole
    void whenRegisterSuccess(){
        CreateUserRequest request = CreateUserRequest.builder()
                .username("user_1")
                .password("user_1")
                .email("user_1@gmail.com")
                .roles(List.of(UserRole.ROLE_ADMIN, UserRole.ROLE_USER))
                .build();

        testClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.username").isEqualTo("user_1")
                .jsonPath("$.email").isEqualTo("user_1@gmail.com");

        Assertions.assertEquals(3, userRepository.count());
        Assertions.assertEquals(3, userInfoRepository.count());
    }


    @Test
    @WithMockAuthAdminRole
    void whenRegisterFail(){
        CreateUserRequest request = CreateUserRequest.builder()
                .username("user")
                .password("user_1")
                .email("user_1@gmail.com")
                .build();

        testClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isBadRequest();
    }

    @Test
    void whenRegisterFail1(){
        CreateUserRequest request = CreateUserRequest.builder()
                .username("user")
                .password("user_1")
                .email("user_1@gmail.com")
                .build();

        testClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isUnauthorized();
    }
}
