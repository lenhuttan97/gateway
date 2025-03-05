package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.service.CreateService;
import com.tl.hp.gateway.features.users.dto.command.CreateUserCommand;
import com.tl.hp.gateway.features.users.dto.entry.CreateUserEntry;

public interface UserService extends CreateService<CreateUserEntry, CreateUserCommand> {
}
