package com.tl.hp.gateway.features.security.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LoginAuthenticationRequest {
    String username;
    String password;
}
