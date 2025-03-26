package com.tl.hp.gateway.features.users.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class GetPasswordUserResponse {
    String username;
    String password;
    @JsonProperty("last_updated")
    Instant lastUpdated;
}
