package com.tl.hp.gateway.features.security;

import com.tl.hp.gateway.features.security.dto.LoginAuthenticationRequest;
import com.tl.hp.gateway.features.security.dto.LoginAuthenticationResponse;
import com.tl.hp.gateway.features.security.dto.RegisterAuthenticationRequest;
import com.tl.hp.gateway.features.security.dto.RegisterAuthenticationResponse;
import reactor.core.publisher.Mono;

public interface AuthenticationService {
    Mono<LoginAuthenticationResponse> login(LoginAuthenticationRequest request);

    Mono<RegisterAuthenticationResponse> register(RegisterAuthenticationRequest request);
}
