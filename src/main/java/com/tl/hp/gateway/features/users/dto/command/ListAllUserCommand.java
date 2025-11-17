package com.tl.hp.gateway.features.users.dto.command;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ListAllUserCommand {
    String username;
    String email;
    Boolean enable;
    String firstName;
    String lastName;
    String refName;
    String phone;
    String address;
    int page;
    int size;
}
