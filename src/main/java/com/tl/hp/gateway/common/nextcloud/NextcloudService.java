package com.tl.hp.gateway.common.nextcloud;

import org.springframework.http.codec.multipart.FilePart;
import reactor.core.publisher.Mono;

public interface NextcloudService {
    String createShareLink(String path, String fileName);
    Mono<Void> upload(String path, String fileName, FilePart file);
    String upload(String path, String fileName, String contentType);
    Void delete(String path, String fileName);
    String getFileUrl(String path, String fileName, String shareToken);
}
