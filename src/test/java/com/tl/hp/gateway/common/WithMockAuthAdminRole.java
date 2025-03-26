package com.tl.hp.gateway.common;


import org.springframework.security.test.context.support.WithMockUser;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@WithMockUser(value = "admin", roles = "ADMIN")
public @interface WithMockAuthAdminRole {
}
