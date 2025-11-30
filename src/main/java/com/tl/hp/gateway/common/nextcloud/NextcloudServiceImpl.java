package com.tl.hp.gateway.common.nextcloud;

import com.tl.hp.gateway.common.nextcloud.entry.NextCloudData;
import com.tl.hp.gateway.common.nextcloud.entry.NextCloudOcs;
import com.tl.hp.gateway.common.nextcloud.entry.NextCloudOcs_listData;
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
    private final String API_SHARE_ENDPOINT = "/ocs/v1.php/apps/files_sharing/api/v1/shares";
    private final String API_SHARE_ENDPOINT_v2 = "/ocs/v2.php/apps/files_sharing/api/v1/shares";
    private final String API_UPLOAD_ENDPOINT = "/remote.php/dav/files";
    @Autowired
    private NextcloudProperties nextcloudProperties;

    @Override
    public NextCloudData createShareLink(String path, String fileName) {
        log.info("create share link file...");
        String pathFile = String.format("%s/%s", path, fileName);

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("path", pathFile);
        formData.add("shareType", "3");
        formData.add("permissions", "1");

        return nextcloudProperties.getWebClient().post()
                .uri(API_SHARE_ENDPOINT)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData(formData))
                .retrieve()
                .bodyToMono(NextcloudOcsResponse_listData.class)
                .map(response -> {
                    log.info("response: {}", response);
                    if (response != null
                            && response.ocs.meta().statuscode() == 100
                            && response.ocs.data().get(0).url() != null) {
                        return response.ocs.data().get(0);
                    }

                    log.info("Nextcloud Service getUrl ERROR: {}", String.format("CREATE PUBLIC SHARE LINK ERROR: %s",
                            isNull(response) ? "RESPONSE IS NULL" : response.ocs.meta().message()));
                    return null;
                })
                .toFuture()
                .join();
    }

    @Override
    public void upload(String path, String fileName, FilePart file) {
        log.info("running Upload file...");
        String fullUri = String.format("%s/%s/%s/%s",
                API_UPLOAD_ENDPOINT,
                nextcloudProperties.getUsername(),
                path,
                fileName);

        log.info("Uploading to: {}", fullUri);

        MediaType contentType = file.headers().getContentType();
        if (contentType == null) {
            contentType = MediaType.APPLICATION_OCTET_STREAM;
        }

        nextcloudProperties.getWebClient()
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
                .then()
                .toFuture()
                .join();
    }

    @Override
    public String upload(String path, String fileName, String contentType) {
        log.info("running Upload file...");

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("path", path + "/" + fileName);
        formData.add("shareType", "3");
        formData.add("permissions", "15");
        log.info("get link upload file...");
        return nextcloudProperties.getWebClient().post()
                .uri(API_SHARE_ENDPOINT)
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
        final String API_ENDPOINT = String.format("%s/%s", API_UPLOAD_ENDPOINT, nextcloudProperties.getUsername());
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

    @Override
    public NextCloudData getFileUrl(String path, String fileName, String shareId) {
        if (isNull(shareId)) {
            return this.createShareLink(path, fileName);
        }

        try{
            return nextcloudProperties.getWebClient().get()
                    .uri(uriBuilder -> uriBuilder
                            .path(API_SHARE_ENDPOINT_v2)
                            .path("/{id}")
                            .build(shareId))
                    .retrieve()
                    .bodyToMono(NextcloudOcsResponse_listData.class)
                    .doOnError(throwable -> {
                        throw new RuntimeException("Error fetching share link", throwable);
                    })
                    .map(response -> {
                        if (response != null
                                && response.ocs.meta().statuscode() == 200
                                && !response.ocs.data().isEmpty()
                                && response.ocs.data().get(0).url() != null) {
                            return response.ocs.data().get(0);
                        }

                        if (response != null
                                && response.ocs.meta().statuscode() != 200
                                && response.ocs.data().isEmpty()) {
                            return this.createShareLink(path, fileName);
                        }
                        return null;
                    })
                    .toFuture()
                    .join();
        } catch (Exception e){
            log.error("Nextcloud Service getUrl EXCEPTION: {}", e.getMessage());
            return this.createShareLink(path, fileName);
        }
    }

    @Data
    private static class NextcloudOcsResponse {
        public NextCloudOcs ocs;
    }

    @Data
    private static class NextcloudOcsResponse_listData {
        public NextCloudOcs_listData ocs;
    }
}