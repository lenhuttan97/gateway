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
    Boolean enable;
    String firstName;
    String lastName;
    String refName;
    String phone;
    String address;
    String language;
    String theme;
    Instant createdAt;
    Instant lastLogin;
}
