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
public class UpdateSettingUserCommand {
    String username;
    UserLanguage language;
    UserTheme theme;
}
