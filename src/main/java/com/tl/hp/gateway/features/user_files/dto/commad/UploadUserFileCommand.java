package com.tl.hp.gateway.features.user_files.dto.commad;

import com.tl.hp.gateway.features.user_files.common.FileContentType;
import com.tl.hp.gateway.features.user_files.common.FileType;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.springframework.http.codec.multipart.FilePart;

@Data
@Builder
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PACKAGE)
public class UploadUserFileCommand {
    String username;
    FileType type;
    FileContentType fileType;
    Boolean isActive;
    FilePart file;
}
