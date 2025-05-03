package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.ListData;
import com.tl.hp.gateway.common.enums.UserRole;
import com.tl.hp.gateway.common.exception.detail.AuthenticationException;
import com.tl.hp.gateway.features.users.common.UserSetting;
import com.tl.hp.gateway.features.users.dto.command.*;
import com.tl.hp.gateway.features.users.dto.entry.CreateUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.UpdateUserEntry;
import com.tl.hp.gateway.features.users.dto.request.ChangePasswordUserRequest;
import com.tl.hp.gateway.features.users.dto.request.CreateUserRequest;
import com.tl.hp.gateway.features.users.dto.request.UpdateUserRequest;
import com.tl.hp.gateway.features.users.dto.response.GetPasswordUserResponse;
import com.tl.hp.gateway.features.users.dto.response.ListAllUserResponse;
import com.tl.hp.gateway.features.users.dto.response.RetrieveUserResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping(value = "/all", produces = "application/json")
    Mono<ListData<ListAllUserResponse>> listAllUser(@RequestParam(value = "username", defaultValue = "") String username,
                                                    @RequestParam(value = "nickname", defaultValue = "") String nickname,
                                                    @RequestParam(value = "email", defaultValue = "") String email,
                                                    @RequestParam(value = "enable", required = false) Boolean enable,
                                                    @RequestParam(value = "page", defaultValue = "0") int page,
                                                    @RequestParam(value = "size", defaultValue = "20") int size) {
        ListAllUserCommand command = ListAllUserCommand.builder()
                .username(username)
                .nickname(nickname)
                .email(email)
                .enable(enable)
                .page(page)
                .size(size)
                .build();

        return service.list(command).map(mapper::mapAll);
    }

    @GetMapping(value = "/{username}", produces = "application/json")
    Mono<RetrieveUserResponse> retrieves(Authentication authentication,
                                         @PathVariable("username") String username) {

        if (!authentication.getAuthorities().contains(new SimpleGrantedAuthority(UserRole.ROLE_ADMIN.name()))
                && !authentication.getName().equals(username)) {
            throw new AuthenticationException("Username");
        }

        ListAllUserCommand command = ListAllUserCommand.builder()
                .username(username)
                .build();

        return service.retrieves(command).map(mapper::mapRetrieve);
    }

    @DeleteMapping(value = "/{username}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    Mono<Void> delete(Authentication authentication,
                      @PathVariable("username") String username) {
        if (!authentication.getAuthorities().contains(new SimpleGrantedAuthority(UserRole.ROLE_ADMIN.name()))
                && !authentication.getName().equals(username)) {
            throw new AuthenticationException("Username");
        }

        return service.delete(username).then();
    }

    @GetMapping(value = "/{username}/password", produces = "application/json")
    Mono<GetPasswordUserResponse> getPassword(Authentication authentication,
                                              @PathVariable("username") String username) {
        if (!authentication.getAuthorities().contains(new SimpleGrantedAuthority(UserRole.ROLE_ADMIN.name()))
                && !authentication.getName().equals(username)) {
            throw new AuthenticationException("Username");
        }
        return service.getPassword(username).map(mapper::map);
    }

    @PutMapping(value = "/{username}/password", produces = "application/json")
    Mono<Void> changePassword(Authentication authentication,
                              @PathVariable("username") String username,
                              @RequestBody @Valid ChangePasswordUserRequest request) {
        if (!authentication.getAuthorities().contains(new SimpleGrantedAuthority(UserRole.ROLE_ADMIN.name()))
                && !authentication.getName().equals(username)) {
            throw new AuthenticationException("Username");
        }
        ChangePasswordUserCommand command = mapper.map(username, request);
        return service.changePassword(command).then();
    }

    @PutMapping(value = "/{username}/setting", consumes = "application/json", produces = "application/json")
    Mono<UserSetting> updateSetting(Authentication authentication,
                                    @PathVariable("username") String username,
                                    @RequestBody @Valid UserSetting request) {

        if (!authentication.getAuthorities().contains(new SimpleGrantedAuthority(UserRole.ROLE_ADMIN.name()))
                && !authentication.getName().equals(username)) {
            throw new AuthenticationException("Username");
        }

        UpdateSettingUserCommand command = mapper.map(username, request);

        return service.updateSetting(command);
    }
}
