package com.tl.hp.gateway.features.users.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.tl.hp.gateway.features.users.common.UserSetting;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PACKAGE)
public class RetrieveUserResponse {
    String id;
    String username;
    String email;
    String nickname;
    @JsonProperty("is_enable")
    Boolean isEnable;
    @JsonProperty("created_at")
    Instant createdAt;
    @JsonProperty("updated_at")
    Instant updateAt;
    @JsonProperty("last_login")
    Instant lastLogin;
    UserSetting setting;
}
