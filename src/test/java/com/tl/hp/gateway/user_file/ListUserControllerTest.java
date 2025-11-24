package com.tl.hp.gateway.user_file;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.common.WithMockAuthUserRole;
import com.tl.hp.gateway.common.nextcloud.NextcloudService;
import com.tl.hp.gateway.common.nextcloud.entry.NextCloudData;
import com.tl.hp.gateway.features.user_files.UserFileRepository;
import org.junit.jupiter.api.*;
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
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ListUserControllerTest {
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

    @BeforeAll
    void setup(){
        when(nextcloudService.getFileUrl("Users", "test.jpg", null))
                .thenReturn(NextCloudData.builder()
                        .url("http://test.jpg")
                        .token("123456789")
                        .id("1")
                        .build());

        when(nextcloudService.getFileUrl("Users", "test_1.jpg", null))
                .thenReturn(NextCloudData.builder()
                        .url("http://test_1.jpg")
                        .token("123456789")
                        .id("1")
                        .build());


        when(nextcloudService.getFileUrl("Users", "test_1.jpg", "123456789"))
                .thenReturn(NextCloudData.builder()
                        .url("http://test_1.jpg")
                        .token("123456789")
                        .id("1")
                        .build());

        when(nextcloudService.getFileUrl("Users", "test.jpg", "123456789"))
                .thenReturn(NextCloudData.builder()
                        .url("http://test.jpg")
                        .token("123456789")
                        .id("1")
                        .build());
    }

    @Test
    @Order(1)
    @WithMockAuthUserRole
    void whenListSuccess() {
        testClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/files")
                        .queryParam("file_type", "AVATAR")
                        .queryParam("file_content_type", "IMAGE")
                        .build())
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.total").isEqualTo(2)
                .jsonPath("$.data[0].id").isEqualTo("4d544fa8-2d38-4ffc-ad62-252e92c3c98a")
                .jsonPath("$.data[0].type").isEqualTo("AVATAR")
                .jsonPath("$.data[0].file_type").isEqualTo("IMAGE")
                .jsonPath("$.data[0].filename").isEqualTo("test_1.jpg")
                .jsonPath("$.data[0].url").isEqualTo("http://test_1.jpg/download");

        Assertions.assertEquals("123456789", userFileRepository.findById("4d544fa8-2d38-4ffc-ad62-252e92c3c98a").get().getShareToken());
    }

    @Test
    @Order(2)
    @WithMockAuthUserRole
    void whenListAllSuccess() {
        testClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/files")
                        .build())
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody()
                .jsonPath("$.total").isEqualTo(3)
                .jsonPath("$.data[0].id").isEqualTo("4d544fa8-2d38-4ffc-ad62-252e92c3c98a")
                .jsonPath("$.data[0].type").isEqualTo("AVATAR")
                .jsonPath("$.data[0].file_type").isEqualTo("IMAGE")
                .jsonPath("$.data[0].filename").isEqualTo("test_1.jpg")
                .jsonPath("$.data[0].url").isEqualTo("http://test_1.jpg/download");
    }
}
