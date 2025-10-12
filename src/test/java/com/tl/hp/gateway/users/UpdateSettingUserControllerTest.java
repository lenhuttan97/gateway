package com.tl.hp.gateway.users;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.common.WithMockAuthAdminRole;
import com.tl.hp.gateway.common.WithMockAuthUserRole;
import com.tl.hp.gateway.common.enums.UserLanguage;
import com.tl.hp.gateway.common.enums.UserTheme;
import com.tl.hp.gateway.features.users.UserRepository;
import com.tl.hp.gateway.features.users.common.UserSetting;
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

import static com.tl.hp.gateway.common.ConstantURL.USER;

@ActiveProfiles(value = "test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(ContainersConfig.class)
@Sql(scripts = {"/sql/delete.sql",
        "/sql/users/insert-into-user.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
@Sql(scripts = "/sql/delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_CLASS)
public class UpdateSettingUserControllerTest {
    @Autowired
    private WebTestClient testClient;
    @Autowired
    private UserRepository userRepository;

    @Test
    @WithMockAuthUserRole
    void whenSuccess(){
        UserSetting request = UserSetting.builder()
                .theme(UserTheme.LIGHT)
                .language(UserLanguage.VI)
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/{username}/setting")
                        .build("user"))
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.theme").isEqualTo("LIGHT")
                .jsonPath("$.language").isEqualTo("VI");

        Assertions.assertEquals("VI", userRepository.findByUsername("user").get().getUserSetting().getLanguage().name());
        Assertions.assertEquals("LIGHT", userRepository.findByUsername("user").get().getUserSetting().getTheme().name());
    }

    @Test
    @WithMockAuthUserRole
    void whenUnauthorized(){
        UserSetting request = UserSetting.builder()
                .theme(UserTheme.LIGHT)
                .language(UserLanguage.VI)
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/{username}/setting")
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
        UserSetting request = UserSetting.builder()
                .theme(UserTheme.LIGHT)
                .language(UserLanguage.VI)
                .build();

        testClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/{username}/setting")
                        .build("user_1"))
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(request))
                .exchange()
                .expectStatus()
                .isNotFound();
    }
}
