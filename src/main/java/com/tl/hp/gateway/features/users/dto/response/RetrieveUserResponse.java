package com.tl.hp.gateway.features.users.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.tl.hp.gateway.common.enums.UserLanguage;
import com.tl.hp.gateway.common.enums.UserTheme;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PACKAGE)
@AllArgsConstructor
@NoArgsConstructor
public class RetrieveUserResponse {
    String id;
    String username;
    String email;
    @JsonProperty("is_enable")
    Boolean isEnable;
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
    @JsonProperty("avatar_url")
    String avatarUrl;
    @JsonProperty("background_url")
    String backgroundUrl;
    @JsonProperty("created_at")
    Instant createdAt;
    @JsonProperty("updated_at")
    Instant updateAt;
    @JsonProperty("last_login")
    Instant lastLogin;
}
