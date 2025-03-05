package com.tl.hp.gateway.features.users.dto.entry;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateUserEntry {
    String username;
    String email;
    String nickname;
}
