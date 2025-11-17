package com.tl.hp.gateway.users;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.common.WithMockAuthAdminRole;
import com.tl.hp.gateway.common.WithMockAuthUserRole;
import com.tl.hp.gateway.common.enums.UserLanguage;
import com.tl.hp.gateway.common.enums.UserTheme;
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
                .email("user_1@gmail.com")
                .firstName("FIRST_NAME")
                .lastName("LAST_NAME")
                .refName("REF_NAME")
                .phone("0123456789")
                .address("ADDRESS")
                .language(UserLanguage.EN)
                .theme(UserTheme.DARK)
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/{username}")
                        .build("user"))
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.email").isEqualTo("user_1@gmail.com")
                .jsonPath("$.first_name").isEqualTo("FIRST_NAME")
                .jsonPath("$.last_name").isEqualTo("LAST_NAME")
                .jsonPath("$.ref_name").isEqualTo("REF_NAME")
                .jsonPath("$.phone").isEqualTo("0123456789")
                .jsonPath("$.address").isEqualTo("ADDRESS")
                .jsonPath("$.language").isEqualTo("EN")
                .jsonPath("$.theme").isEqualTo("DARK");
    }


    @Test
    @WithMockAuthUserRole
    void whenUpdateSuccess_2(){
        UpdateUserRequest request = UpdateUserRequest.builder()
                .email("user_1@gmail.com")
                .firstName("FIRST_NAME")
                .lastName("LAST_NAME")
                .refName("REF_NAME")
                .phone("0123456789")
                .address("ADDRESS")
                .language(UserLanguage.EN)
                .theme(UserTheme.DARK)
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/{username}")
                        .build("user"))
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.email").isEqualTo("user_1@gmail.com")
                .jsonPath("$.first_name").isEqualTo("FIRST_NAME")
                .jsonPath("$.last_name").isEqualTo("LAST_NAME")
                .jsonPath("$.ref_name").isEqualTo("REF_NAME")
                .jsonPath("$.phone").isEqualTo("0123456789")
                .jsonPath("$.address").isEqualTo("ADDRESS")
                .jsonPath("$.language").isEqualTo("EN")
                .jsonPath("$.theme").isEqualTo("DARK");
    }

    @Test
    @WithMockAuthUserRole
    void whenUnauthorized(){
        UpdateUserRequest request = UpdateUserRequest.builder()
                .email("user_1@gmail.com")
                .firstName("FIRST_NAME")
                .lastName("LAST_NAME")
                .refName("REF_NAME")
                .phone("0123456789")
                .address("ADDRESS")
                .language(UserLanguage.EN)
                .theme(UserTheme.DARK)
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/{username}")
                        .build("admin"))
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
                .email("user_1@gmail.com")
                .firstName("FIRST_NAME")
                .lastName("LAST_NAME")
                .refName("REF_NAME")
                .phone("0123456789")
                .address("ADDRESS")
                .language(UserLanguage.EN)
                .theme(UserTheme.DARK)
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/{username}")
                        .build("user_nonexist"))
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isNotFound();
    }


    @Test
    @WithMockAuthAdminRole
    void whenBabRequest(){
        UpdateUserRequest request = UpdateUserRequest.builder()
                .email("user_1@gmail.com")
                .firstName("FIRST_NAME")
                .lastName("LAST_NAME")
                .refName("REF_NAME")
                .phone("BAB_REQUEST")
                .address("ADDRESS")
                .language(UserLanguage.EN)
                .theme(UserTheme.DARK)
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/{username}")
                        .build("user"))
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isBadRequest();
    }
}
