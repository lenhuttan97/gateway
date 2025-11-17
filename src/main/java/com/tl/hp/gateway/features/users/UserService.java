package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.ListData;
import com.tl.hp.gateway.common.service.CreateService;
import com.tl.hp.gateway.common.service.DeleteService;
import com.tl.hp.gateway.common.service.ListService;
import com.tl.hp.gateway.common.service.UpdateService;
import com.tl.hp.gateway.features.users.dto.command.ChangePasswordUserCommand;
import com.tl.hp.gateway.features.users.dto.command.CreateUserCommand;
import com.tl.hp.gateway.features.users.dto.command.ListAllUserCommand;
import com.tl.hp.gateway.features.users.dto.command.UpdateUserCommand;
import com.tl.hp.gateway.features.users.dto.entry.CreateUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.GetPasswordUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.ListAllUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.UpdateUserEntry;
import com.tl.hp.gateway.features.users.dto.response.RetrieveUserResponse;
import reactor.core.publisher.Mono;

public interface UserService extends CreateService<CreateUserEntry, CreateUserCommand>,
        UpdateService<UpdateUserEntry, UpdateUserCommand>,
        ListService<ListData<ListAllUserEntry>, ListAllUserCommand>,
        DeleteService<Void, String> {
    Mono<RetrieveUserResponse> retrieves(ListAllUserCommand command);
    Mono<GetPasswordUserEntry> getPassword(String username);
    Mono<Void> changePassword(ChangePasswordUserCommand command);
}
