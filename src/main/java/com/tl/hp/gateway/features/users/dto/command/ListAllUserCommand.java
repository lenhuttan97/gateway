package com.tl.hp.gateway.features.users.dto.command;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ListAllUserCommand {
    String username;
    String nickname;
    String email;
    Boolean enable;
    int page;
    int size;
}
