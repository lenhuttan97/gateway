package com.tl.hp.gateway.features.security.dto;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RegisterAuthenticationResponse {
    String username;
    String email;
    String nickname;
}
