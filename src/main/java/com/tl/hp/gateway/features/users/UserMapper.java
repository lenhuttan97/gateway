package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.ListData;
import com.tl.hp.gateway.features.users.dto.command.CreateUserCommand;
import com.tl.hp.gateway.features.users.dto.entry.CreateUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.ListAllUserEntry;
import com.tl.hp.gateway.features.users.dto.response.ListAllUserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
    CreateUserCommand map(String username, String password, String email, String nickname);

    CreateUserEntry map(User user);

    ListData<ListAllUserResponse> mapAll(ListData<ListAllUserEntry> entries);

    ListAllUserResponse map(ListAllUserEntry entry);
}
