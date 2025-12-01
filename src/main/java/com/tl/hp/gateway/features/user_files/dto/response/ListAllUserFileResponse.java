package com.tl.hp.gateway.features.user_files.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.tl.hp.gateway.features.user_files.common.FileContentType;
import com.tl.hp.gateway.features.user_files.common.FileType;
import lombok.Data;

@Data
public class ListAllUserFileResponse {
    String id;
    FileType type;
    @JsonProperty("file_type")
    FileContentType fileType;
    String filename;
    String url;
    @JsonProperty("is_active")
    Boolean isActive;
}
