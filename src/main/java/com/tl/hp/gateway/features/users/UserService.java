package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.service.CreateService;
import com.tl.hp.gateway.common.service.UpdateService;
import com.tl.hp.gateway.features.users.dto.command.CreateUserCommand;
import com.tl.hp.gateway.features.users.dto.command.UpdateUserCommand;
import com.tl.hp.gateway.features.users.dto.entry.CreateUserEntry;
import com.tl.hp.gateway.features.users.dto.entry.UpdateUserEntry;

public interface UserService extends CreateService<CreateUserEntry, CreateUserCommand>,
        UpdateService<UpdateUserEntry, UpdateUserCommand> {
}
