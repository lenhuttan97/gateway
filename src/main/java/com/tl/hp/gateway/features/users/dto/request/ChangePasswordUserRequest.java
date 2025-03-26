package com.tl.hp.gateway.features.users.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChangePasswordUserRequest {
    @NotBlank
    @JsonProperty("old_password")
    String oldPassword;
    @NotBlank
    @JsonProperty("new_password")
    String newPassword;
}
