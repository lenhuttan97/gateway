package com.tl.hp.gateway.features.security;

import com.tl.hp.gateway.features.security.dto.RegisterAuthenticationResponse;
import com.tl.hp.gateway.features.users.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AuthenticationMapper {
    RegisterAuthenticationResponse map(User user);
}
