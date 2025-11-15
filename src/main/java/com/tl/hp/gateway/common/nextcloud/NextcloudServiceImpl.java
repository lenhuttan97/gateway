package com.tl.hp.gateway.common.nextcloud;

import com.tl.hp.gateway.common.nextcloud.entry.NextCloudOcs;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import reactor.core.publisher.Mono;

import static java.util.Objects.isNull;

@Service
@Slf4j
public class NextcloudServiceImpl implements NextcloudService {
    @Autowired
    private NextcloudProperties nextcloudProperties;

    @Override
    public String getUrl(String path) {
        log.info("get link file...");
        final String API_ENDPOINT = "/ocs/v1.php/apps/files_sharing/api/v1/shares";

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("path", path);
        formData.add("shareType", "3");
        formData.add("permissions", "1");

        return nextcloudProperties.getWebClient().post()
                .uri(API_ENDPOINT)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData(formData))
                .retrieve()
                .bodyToMono(NextcloudOcsResponse.class)
                .map(response -> {
                    if (response != null
                            && response.ocs.meta().statuscode() == 100
                            && response.ocs.data().url() != null) {
                        return response.ocs.data().url() + "/download";
                    }

                    log.info("Nextcloud Service getUrl ERROR: {}", String.format("CREATE PUBLIC SHARE LINK ERROR: %s",
                            isNull(response) ? "RESPONSE IS NULL" : response.ocs.meta().message()));
                    return null;
                })
                .toFuture()
                .join();
    }

    @Override
    public Mono<Void> upload(String path, String fileName, FilePart file) {
        log.info("running Upload file...");
        String fullUri = String.format("/remote.php/dav/files/%s/%s/%s",
                nextcloudProperties.getUsername(),
                path,
                fileName);

        log.info("Uploading to: {}", fullUri);

        MediaType contentType = file.headers().getContentType();
        if (contentType == null) {
            contentType = MediaType.APPLICATION_OCTET_STREAM;
        }

        return nextcloudProperties.getWebClient()
                .put()
                .uri(fullUri)
                .contentType(contentType)
                .body(BodyInserters.fromDataBuffers(file.content()))
                .retrieve()
                .onStatus(HttpStatusCode::isError, response ->
                        response.bodyToMono(String.class)
                                .flatMap(body -> Mono.error(new RuntimeException(
                                        "Upload failed: " + response.statusCode() + " - " + body
                                )))
                )
                .toBodilessEntity()
                .then();
    }

    @Override
    public String upload(String path, String fileName, String contentType) {
        log.info("running Upload file...");
        final String API_ENDPOINT = "/ocs/v1.php/apps/files_sharing/api/v1/shares";

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("path",path + "/" +fileName);
        formData.add("shareType", "3");
        formData.add("permissions", "15");
        log.info("get link upload file...");
        return nextcloudProperties.getWebClient().post()
                .uri(API_ENDPOINT)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData(formData))
                .retrieve()
                .onStatus(HttpStatusCode::isError, response -> {
                    return response.bodyToMono(String.class)
                            .flatMap(errorBody -> Mono.error(
                                    new RuntimeException("Upload failed with status " + response.statusCode() + ": " + errorBody)
                            ));
                })
                .onStatus(HttpStatusCode::is2xxSuccessful, response -> {
                    return response.bodyToMono(String.class).flatMap(res -> {
                        log.info(res);
                        return response.createException();
                    });
                })
                .toBodilessEntity()
                .then()
                .toFuture().join().toString();
    }

    @Override
    public Void delete(String path, String fileName) {
        log.info("running Upload file...");
        final String API_ENDPOINT = String.format("/remote.php/dav/files/%s", nextcloudProperties.getUsername());
        String fullUri = String.format("%s/%s/%s", API_ENDPOINT, path, fileName);
        return nextcloudProperties.getWebClient().delete()
                .uri(fullUri)
                .retrieve()
                .onStatus(HttpStatusCode::isError, response -> {
                    return response.bodyToMono(String.class)
                            .flatMap(errorBody -> Mono.error(
                                    new RuntimeException("Delete failed with status " + response.statusCode() + ": " + errorBody)
                            ));
                })
                .toBodilessEntity()
                .then()
                .toFuture().join();
    }

    @Data
    private static class NextcloudOcsResponse {
        public NextCloudOcs ocs;
    }
}