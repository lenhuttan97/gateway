package com.tl.hp.gateway.users;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.common.WithMockAuthUserRole;
import com.tl.hp.gateway.features.users.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.reactive.server.WebTestClient;

import static com.tl.hp.gateway.common.ConstantURL.USER;

@ActiveProfiles(value = "test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(ContainersConfig.class)
@Sql(scripts = {"/sql/delete.sql",
        "/sql/users/insert-into-user.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
@Sql(scripts = "/sql/delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_CLASS)
public class GetPasswordUserControllerTest {
    @Autowired
    private WebTestClient testClient;
    @Autowired
    private UserRepository userRepository;

    @Test
    @WithMockAuthUserRole
    void checkDataResult_1(){
        testClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/{username}/password")
                        .build("user"))
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.username").isEqualTo("user")
                .jsonPath("$.password").isEqualTo("user")
                .jsonPath("$.last_updated").isEqualTo(null);
    }
}
