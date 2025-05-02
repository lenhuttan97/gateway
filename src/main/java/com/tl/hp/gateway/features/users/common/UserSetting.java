package com.tl.hp.gateway.features.users.common;

import com.tl.hp.gateway.common.enums.UserLanguage;
import com.tl.hp.gateway.common.enums.UserTheme;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserSetting {
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private UserLanguage language = UserLanguage.VI;
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private UserTheme theme = UserTheme.LIGHT;
}
