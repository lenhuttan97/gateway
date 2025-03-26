package com.tl.hp.gateway.features.users.dao;

import com.tl.hp.gateway.features.users.dto.entry.ListAllUserEntry;

import java.util.List;

public interface UserDao {
    List<ListAllUserEntry> listAll(String username,
                                   String nickname,
                                   String email,
                                   String enable,
                                   String usernameExact,
                                   int page,
                                   int size);
}
