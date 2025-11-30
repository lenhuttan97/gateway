package com.tl.hp.gateway.user_file;

import com.tl.hp.gateway.common.ContainersConfig;
import com.tl.hp.gateway.common.WithMockAuthUserRole;
import com.tl.hp.gateway.common.nextcloud.NextcloudService;
import com.tl.hp.gateway.features.user_files.UserFileRepository;
import com.tl.hp.gateway.features.user_files.common.FileContentType;
import com.tl.hp.gateway.features.user_files.common.FileType;
import com.tl.hp.gateway.features.user_files.dto.request.UploadUserFileRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DefaultDataBufferFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.nio.file.Path;

import static com.tl.hp.gateway.common.ConstantURL.USER;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ActiveProfiles(value = "test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(ContainersConfig.class)
@Sql(scripts = {"/sql/delete.sql",
        "/sql/users/insert-into-user.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
@Sql(scripts = "/sql/delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_CLASS)
public class UploadUserControllerTest {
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
    void whenUploadSuccess() {
        DataBuffer dataBuffer = new DefaultDataBufferFactory().wrap("hello".getBytes());
        Flux<DataBuffer> content = Flux.just(dataBuffer);

        FilePart filePart = mock(FilePart.class);

        when(filePart.filename()).thenReturn("avatar.png");
        when(filePart.name()).thenReturn("file");
        when(filePart.headers()).thenReturn(new HttpHeaders());
        when(filePart.content()).thenReturn(content);
        when(filePart.transferTo(any(Path.class)))
                .thenReturn(Mono.empty()); // hành vi transferTo

        // Request JSON part
        UploadUserFileRequest request = UploadUserFileRequest.builder()
                .type(FileType.AVATAR)
                .fileType(FileContentType.IMAGE)
                .build();

        // Multipart builder
        MultipartBodyBuilder builder = new MultipartBodyBuilder();
        builder.part("file_type", FileType.AVATAR.name());
        builder.part("file_content_type", FileContentType.IMAGE.name());
        builder.part("file", filePart)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "form-data; name=\"file\"; filename=\"avatar.png\"")
                .contentType(MediaType.IMAGE_PNG);

        testClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path(USER)
                        .path("/files")
                        .build())
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .bodyValue(builder.build())
                .exchange()
                .expectStatus()
                .isCreated();
        Assertions.assertEquals(4, userFileRepository.count());
    }
}
