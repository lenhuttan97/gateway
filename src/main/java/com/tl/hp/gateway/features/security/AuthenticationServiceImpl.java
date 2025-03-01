package com.tl.hp.gateway.features.security;

import com.tl.hp.gateway.common.exception.detail.AuthenticationException;
import com.tl.hp.gateway.config.security.JwtUtil;
import com.tl.hp.gateway.config.security.SecurityPasswordEncoder;
import com.tl.hp.gateway.features.security.dto.LoginAuthenticationRequest;
import com.tl.hp.gateway.features.security.dto.LoginAuthenticationResponse;
import com.tl.hp.gateway.features.users.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import static java.util.Objects.isNull;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    @Autowired
    private UserService userService;
    @Autowired
    private SecurityPasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Mono<LoginAuthenticationResponse> login(LoginAuthenticationRequest request) {
        return userService.findByUsername(request.getUsername())
                .map(userDetail -> {
                    if (!passwordEncoder.encode(request.getPassword()).equals(userDetail.getPassword())) {
                        throw new AuthenticationException("Login false.");
                    }
                    return new LoginAuthenticationResponse(jwtUtil.generateToken(userDetail));
                });
    }
}
