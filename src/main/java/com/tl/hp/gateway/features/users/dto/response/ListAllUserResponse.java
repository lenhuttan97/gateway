package com.tl.hp.gateway.features.users.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PACKAGE)
public class ListAllUserResponse {
    String id;
    String username;
    String email;
    String nickname;
    Boolean enable;
    @JsonProperty("created_at")
    Instant createdAt;
    @JsonProperty("last_login")
    Instant lastLogin;
}
