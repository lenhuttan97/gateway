package com.tl.hp.gateway.features.users.dto.command;

import com.tl.hp.gateway.common.enums.UserRole;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateUserCommand {
    String username;
    String password;
    String email;
    List<UserRole> roles;
    String nickname;
}
