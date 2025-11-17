package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.ListData;
import com.tl.hp.gateway.features.users.dto.command.ChangePasswordUserCommand;
import com.tl.hp.gateway.features.users.dto.command.CreateUserCommand;
import com.tl.hp.gateway.features.users.dto.command.UpdateUserCommand;
import com.tl.hp.gateway.features.users.dto.entry.CreateUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.GetPasswordUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.ListAllUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.UpdateUserEntry;
import com.tl.hp.gateway.features.users.dto.request.ChangePasswordUserRequest;
import com.tl.hp.gateway.features.users.dto.request.UpdateUserRequest;
import com.tl.hp.gateway.features.users.dto.response.GetPasswordUserResponse;
import com.tl.hp.gateway.features.users.dto.response.ListAllUserResponse;
import com.tl.hp.gateway.features.users.dto.response.UpdateUserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
    CreateUserCommand map(String username, String password, String email, String nickname);

    CreateUserEntry map(User user);

    UpdateUserCommand map(String username, UpdateUserRequest request);

    UpdateUserResponse map(UpdateUserEntry entry);

    ListData<ListAllUserResponse> mapAll(ListData<ListAllUserEntry> entries);

    GetPasswordUserResponse map(GetPasswordUserEntry entry);

    ChangePasswordUserCommand map(String username, ChangePasswordUserRequest request);
}
