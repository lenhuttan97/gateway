package com.tl.hp.gateway.features.users.dto.entry;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PACKAGE)
public class ListAllUserEntry {
    String id;
    String username;
    String email;
    String nickname;
    Boolean enable;
    Instant createdAt;
    Instant lastLogin;
}
