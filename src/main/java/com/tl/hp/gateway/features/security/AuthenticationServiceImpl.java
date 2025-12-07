package com.tl.hp.gateway.features.security;

import com.tl.hp.gateway.common.enums.EventType;
import com.tl.hp.gateway.common.enums.UserRole;
import com.tl.hp.gateway.common.exception.detail.AuthenticationException;
import com.tl.hp.gateway.common.exception.detail.BadRequestException;
import com.tl.hp.gateway.communication.pusher.UserEventSender;
import com.tl.hp.gateway.config.security.CustomUserDetails;
import com.tl.hp.gateway.config.security.JwtUtil;
import com.tl.hp.gateway.config.security.SecurityPasswordEncoder;
import com.tl.hp.gateway.features.security.dto.LoginAuthenticationRequest;
import com.tl.hp.gateway.features.security.dto.LoginAuthenticationResponse;
import com.tl.hp.gateway.features.security.dto.RegisterAuthenticationRequest;
import com.tl.hp.gateway.features.users.User;
import com.tl.hp.gateway.features.users.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;


@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private SecurityPasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserEventSender userEventSender;

    @Override
    public Mono<LoginAuthenticationResponse> login(LoginAuthenticationRequest request) {
        return Mono.just(request)
                .publishOn(Schedulers.boundedElastic())
                .map(req -> {
                    User user = userRepository.findByUsername(request.getUsername())
                            .orElseThrow(() -> new AuthenticationException("Wrong username"));

                    if (!passwordEncoder.encode(request.getPassword()).equals(user.getPassword())) {
                        throw new AuthenticationException("Wrong password");
                    }

                    userRepository.updateLastLogin(req.getUsername());
                    return new LoginAuthenticationResponse(
                            jwtUtil.generateToken(CustomUserDetails.builder()
                                    .username(user.getUsername())
                                    .enabled(user.getIsEnable())
                                    .password(user.getPassword())
                                    .roles(user.getRoles())
                                    .build()),
                            user.getUsername(),
                            user.getEmail()
                    );
                }).doOnSuccess(entry -> userRepository.findByUsername(request.getUsername())
                        .ifPresent(user -> userEventSender.sendUserEvent(EventType.CREATE, user.getId())));
    }

    @Override
    public Mono<LoginAuthenticationResponse> register(RegisterAuthenticationRequest request) {
        return Mono.just(request)
                .publishOn(Schedulers.boundedElastic())
                .map(req -> {
                    if (userRepository.isExistUsername(req.getUsername())) {
                        throw new BadRequestException("Username Is Exist!");
                    }

                    if (userRepository.isExistEmail(req.getEmail())) {
                        throw new BadRequestException("Email Is Exist!");
                    }

                    User user = userRepository.save(User.builder()
                            .username(req.getUsername())
                            .password(passwordEncoder.encode(request.getPassword()))
                            .roles(List.of(UserRole.ROLE_USER))
                            .email(req.getEmail())
                            .build());

                    return new LoginAuthenticationResponse(
                            jwtUtil.generateToken(CustomUserDetails.builder()
                                    .username(user.getUsername())
                                    .enabled(user.getIsEnable())
                                    .password(user.getPassword())
                                    .roles(user.getRoles())
                                    .build()),
                            user.getUsername(),
                            user.getEmail()
                    );
                })
                .doOnSuccess(entry -> userRepository.findByUsername(request.getUsername())
                        .ifPresent(user -> userEventSender.sendUserEvent(EventType.CREATE, user.getId())));
    }
}
