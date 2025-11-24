package com.tl.hp.gateway.users;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.common.WithMockAuthUserRole;
import com.tl.hp.gateway.common.nextcloud.NextcloudService;
import com.tl.hp.gateway.common.nextcloud.entry.NextCloudData;
import com.tl.hp.gateway.features.users.UserRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.reactive.server.WebTestClient;

import static com.tl.hp.gateway.common.ConstantURL.USER;
import static org.mockito.Mockito.when;

@ActiveProfiles(value = "test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(ContainersConfig.class)
@Sql(scripts = {"/sql/delete.sql",
        "/sql/users/insert-into-user.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
@Sql(scripts = "/sql/delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_CLASS)
public class RetrievesUserControllerTest {
    @Autowired
    private WebTestClient testClient;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private NextcloudService nextcloudService;

    @TestConfiguration
    static class MockNextcloudConfig {
        @Bean
        public NextcloudService nextcloudService() {
            return Mockito.mock(NextcloudService.class);
        }
    }

    @BeforeAll
    void setup(){
        when(nextcloudService.getFileUrl("Users", "test_1.jpg", null))
                .thenReturn(NextCloudData.builder()
                        .url("http://test_1.jpg")
                        .token("123456789")
                        .id("1")

                        .build());
    }

    @Test
    @WithMockAuthUserRole
    void checkDataResult_1(){
        testClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/{username}")
                        .build("user"))
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo("8d544fa8-2d38-4ffc-ad62-252e92c3c98a")
                .jsonPath("$.username").isEqualTo("user")
                .jsonPath("$.email").isEqualTo("user@gmail.com")
                .jsonPath("$.is_enable").isEqualTo("true")
                .jsonPath("$.created_at").isEqualTo("2025-03-04T17:00:20.443Z")
                .jsonPath("$.last_login").isEqualTo(null)
                .jsonPath("$.first_name").isEqualTo("user")
                .jsonPath("$.last_name").isEqualTo("user")
                .jsonPath("$.ref_name").isEqualTo("user")
                .jsonPath("$.phone").isEqualTo("123456789")
                .jsonPath("$.address").isEqualTo("address")
                .jsonPath("$.language").isEqualTo("VI")
                .jsonPath("$.theme").isEqualTo("LIGHT")
                .jsonPath("$.avatar_url").isEqualTo("http://test_1.jpg/download")
                .jsonPath("$.background_url").isEqualTo("http://test_1.jpg/download");
    }
}
