package com.tl.hp.gateway.common.nextcloud;

import com.tl.hp.gateway.common.nextcloud.entry.NextCloudData;
import org.springframework.http.codec.multipart.FilePart;
import reactor.core.publisher.Mono;

public interface NextcloudService {
    NextCloudData createShareLink(String path, String fileName);
    Mono<Void> upload(String path, String fileName, FilePart file);
    String upload(String path, String fileName, String contentType);
    Void delete(String path, String fileName);
    NextCloudData getFileUrl(String path, String fileName, String shareToken);
}
