package com.tl.hp.gateway.features.users.dto.entry;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GetPasswordUserEntry {
    String username;
    String password;
    Instant lastUpdated;
}
