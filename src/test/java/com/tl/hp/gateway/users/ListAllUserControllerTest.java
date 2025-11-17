package com.tl.hp.gateway.users;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.common.WithMockAuthAdminRole;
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
public class ListAllUserControllerTest {
    @Autowired
    private WebTestClient testClient;
    @Autowired
    private UserRepository userRepository;

    @Test
    @WithMockAuthAdminRole
    void checkDataResult_1(){
        testClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/all")
                        .build())
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.total").isEqualTo(2)
                .jsonPath("$.data[0].id").isEqualTo("9d544fa8-2d38-4ffc-ad62-252e92c3c98a")
                .jsonPath("$.data[0].username").isEqualTo("admin")
                .jsonPath("$.data[0].email").isEqualTo("admin@gmail.com")
                .jsonPath("$.data[0].enable").isEqualTo("true")
                .jsonPath("$.data[0].first_name").isEqualTo("admin")
                .jsonPath("$.data[0].last_name").isEqualTo("admin")
                .jsonPath("$.data[0].ref_name").isEqualTo("admin")
                .jsonPath("$.data[0].phone").isEqualTo("987654321")
                .jsonPath("$.data[0].address").isEqualTo("address")
                .jsonPath("$.data[0].language").isEqualTo("VI")
                .jsonPath("$.data[0].theme").isEqualTo("LIGHT")
                .jsonPath("$.data[0].created_at").isEqualTo("2025-03-04T17:00:20.443Z")
                .jsonPath("$.data[0].last_login").isEqualTo(null);
    }

    @Test
    @WithMockAuthAdminRole
    void checkDataResult_2(){
        testClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/all")
                        .queryParam("username", "admin")
                        .queryParam("email", "admin@gmail.com")
                        .queryParam("enable", true)
                        .build())
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.total").isEqualTo(1)
                .jsonPath("$.data[0].id").isEqualTo("9d544fa8-2d38-4ffc-ad62-252e92c3c98a")
                .jsonPath("$.data[0].username").isEqualTo("admin")
                .jsonPath("$.data[0].email").isEqualTo("admin@gmail.com")
                .jsonPath("$.data[0].enable").isEqualTo("true")
                .jsonPath("$.data[0].created_at").isEqualTo("2025-03-04T17:00:20.443Z")
                .jsonPath("$.data[0].last_login").isEqualTo(null);
    }
}
