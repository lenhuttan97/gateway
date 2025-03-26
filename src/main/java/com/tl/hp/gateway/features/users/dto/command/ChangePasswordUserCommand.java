package com.tl.hp.gateway.features.users.dto.command;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChangePasswordUserCommand {
    String username;
    String oldPassword;
    String newPassword;
}
