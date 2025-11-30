package com.tl.hp.gateway.features.user_files;

import com.tl.hp.gateway.common.ListData;
import com.tl.hp.gateway.features.user_files.common.FileContentType;
import com.tl.hp.gateway.features.user_files.common.FileType;
import com.tl.hp.gateway.features.user_files.dto.commad.UploadUserFileCommand;
import com.tl.hp.gateway.features.user_files.dto.entry.ListAllUserFileEntry;
import com.tl.hp.gateway.features.user_files.dto.response.ListAllUserFileResponse;
import org.mapstruct.Mapper;
import org.springframework.http.codec.multipart.FilePart;

@Mapper(componentModel = "spring")
public interface UserFileMapper {
    UploadUserFileCommand map(String username, FileType type, FileContentType fileType, Boolean isActive, FilePart file);
    ListData<ListAllUserFileResponse> map(ListData<ListAllUserFileEntry> entries);
}
