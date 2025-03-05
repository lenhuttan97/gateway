package com.tl.hp.gateway.features.security;


import com.tl.hp.gateway.features.security.dto.LoginAuthenticationRequest;
import com.tl.hp.gateway.features.security.dto.LoginAuthenticationResponse;
import com.tl.hp.gateway.features.security.dto.RegisterAuthenticationRequest;
import com.tl.hp.gateway.features.security.dto.RegisterAuthenticationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class AuthenticationController {
    @Autowired
    private AuthenticationService service;

    @PostMapping("/login")
    public Mono<LoginAuthenticationResponse> login(@RequestBody LoginAuthenticationRequest request) {
        return service.login(request);
    }

    @PostMapping("/register")
    public Mono<RegisterAuthenticationResponse> register(@RequestBody RegisterAuthenticationRequest request) {
        return service.register(request);
    }
}
