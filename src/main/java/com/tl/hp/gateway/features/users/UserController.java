package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.features.users.dto.command.CreateUserCommand;
import com.tl.hp.gateway.features.users.dto.entry.CreateUserEntry;
import com.tl.hp.gateway.features.users.dto.request.CreateUserRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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
}
