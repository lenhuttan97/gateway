package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.enums.UserRole;
import com.tl.hp.gateway.common.exception.detail.AuthenticationException;
import com.tl.hp.gateway.features.users.dto.command.CreateUserCommand;
import com.tl.hp.gateway.features.users.dto.command.UpdateUserCommand;
import com.tl.hp.gateway.features.users.dto.entry.CreateUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.UpdateUserEntry;
import com.tl.hp.gateway.features.users.dto.request.CreateUserRequest;
import com.tl.hp.gateway.features.users.dto.request.UpdateUserRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import static com.tl.hp.gateway.common.ConstantURL.USER;

@RestController
@RequestMapping(value = USER)
public class UserController {
    @Autowired
    private UserService service;
    @Autowired
    private UserMapper mapper;


    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping(produces = "application/json", consumes = "application/json")
    public Mono<CreateUserEntry> register(@RequestBody CreateUserRequest request) {
        CreateUserCommand command = CreateUserCommand.builder()
                .username(request.getUsername())
                .password(request.getPassword())
                .roles(request.getRoles())
                .email(request.getEmail())
                .nickname(request.getNickname())
                .build();
        return service.create(command);
    }


    @PutMapping(produces = "application/json", consumes = "application/json")
    public Mono<UpdateUserEntry> update(Authentication authentication,
                                        @RequestBody UpdateUserRequest request) {
        if (!authentication.getAuthorities().contains(new SimpleGrantedAuthority(UserRole.ROLE_ADMIN.name()))
                && !authentication.getName().equals(request.getUsername())) {
            throw new AuthenticationException("Username");
        }
        UpdateUserCommand command = UpdateUserCommand.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .nickname(request.getNickname())
                .build();
        return service.update(command);
    }
}
