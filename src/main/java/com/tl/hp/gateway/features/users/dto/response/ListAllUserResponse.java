package com.tl.hp.gateway.features.users.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.tl.hp.gateway.common.enums.UserLanguage;
import com.tl.hp.gateway.common.enums.UserTheme;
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
    Boolean enable;
    @JsonProperty("first_name")
    String firstName;
    @JsonProperty("last_name")
    String lastName;
    @JsonProperty("ref_name")
    String refName;
    String phone;
    String address;
    UserLanguage language;
    UserTheme theme;
    @JsonProperty("created_at")
    Instant createdAt;
    @JsonProperty("last_login")
    Instant lastLogin;
}
