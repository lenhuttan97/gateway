package com.tl.hp.gateway.features.users.dto.entry;

import com.tl.hp.gateway.common.enums.UserLanguage;
import com.tl.hp.gateway.common.enums.UserTheme;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateUserEntry {
    @NotBlank
    @Email
    String email;
    String firstName;
    String lastName;
    String refName;
    String phone;
    String address;
    UserLanguage language;
    UserTheme theme;
}
