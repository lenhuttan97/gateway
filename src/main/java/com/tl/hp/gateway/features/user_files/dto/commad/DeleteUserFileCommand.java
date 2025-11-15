package com.tl.hp.gateway.features.user_files.dto.commad;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PACKAGE)
public class DeleteUserFileCommand {
    String username;
    String id;
}
