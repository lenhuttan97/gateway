package com.tl.hp.gateway.features.security.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RegisterAuthenticationRequest {
    @NotBlank
    String username;
    @NotBlank
    String password;
    @NotBlank
    @Email
    String email;
    String nickname;
}
