package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.enums.UserRole;
import com.tl.hp.gateway.config.security.CustomUserDetails;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private Map<String, CustomUserDetails> data;

    @PostConstruct
    public void init() {
        data = new HashMap<>();

        //username:passwowrd -> user:user
        data.put("user", new CustomUserDetails("user", "Knz44p2aXjDcjcsbhQJ3bCXEe4sEp5WhMvTNy1LVwa8=", true, List.of(UserRole.ROLE_USER)));

        //username:passwowrd -> admin:admin
        data.put("admin", new CustomUserDetails("admin", "+f4i1iURW6nUyGK60vfJaWYTWHUi4S88Ef2szj3N16U=", true, List.of(UserRole.ROLE_ADMIN)));
    }

    public Mono<CustomUserDetails> findByUsername(String username) {
        return Mono.justOrEmpty(data.get(username));
    }
}
