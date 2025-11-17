package com.tl.hp.gateway.features.users.dto.command;

import com.tl.hp.gateway.common.enums.UserLanguage;
import com.tl.hp.gateway.common.enums.UserTheme;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UpdateUserCommand {
    String username;
    String email;
    String firstName;
    String lastName;
    String refName;
    String phone;
    String address;
    UserLanguage language;
    UserTheme theme;
}
