package com.tl.hp.gateway.features.user_files.dto.entry;

import com.tl.hp.gateway.features.user_files.common.FileContentType;
import com.tl.hp.gateway.features.user_files.common.FileType;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PACKAGE)
public class ListAllUserFileEntry {
    String id;
    FileType type;
    FileContentType fileType;
    String filename;
    String url;
    Boolean isActive;
}
