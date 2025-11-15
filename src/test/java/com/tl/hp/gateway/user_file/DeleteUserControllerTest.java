package com.tl.hp.gateway.user_file;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.common.WithMockAuthUserRole;
import com.tl.hp.gateway.common.nextcloud.NextcloudService;
import com.tl.hp.gateway.features.user_files.UserFileRepository;
import org.junit.jupiter.api.Assertions;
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

@ActiveProfiles(value = "test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(ContainersConfig.class)
@Sql(scripts = {"/sql/delete.sql",
        "/sql/users/insert-into-user.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
@Sql(scripts = "/sql/delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_CLASS)
public class DeleteUserControllerTest {
    @Autowired
    private WebTestClient testClient;
    @Autowired
    private UserFileRepository userFileRepository;

    @Autowired
    private NextcloudService nextcloudService;

    @TestConfiguration
    static class MockNextcloudConfig {
        @Bean
        public NextcloudService nextcloudService() {
            return Mockito.mock(NextcloudService.class);
        }
    }

    @Test
    @WithMockAuthUserRole
    void whenDeleteSuccess() {
        testClient.delete()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/files/3d544fa8-2d38-4ffc-ad62-252e92c3c98a")
                        .build())
                .exchange()
                .expectStatus()
                .isNoContent();
        Assertions.assertEquals(2, userFileRepository.count());
    }
}
