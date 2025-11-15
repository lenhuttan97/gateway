package com.tl.hp.gateway.features.user_files.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.tl.hp.gateway.features.user_files.common.FileContentType;
import com.tl.hp.gateway.features.user_files.common.FileType;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UploadUserFileRequest {
    @NotNull
    @JsonProperty("file_type")
    FileType type;
    @NotNull
    @JsonProperty("file_content_type")
    FileContentType fileType;
    @JsonProperty("is_active")
    Boolean isActive;
}
