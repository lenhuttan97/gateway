package com.tl.hp.gateway.features.users.dao;

import com.tl.hp.gateway.features.users.dto.entry.ListAllUserEntry;

import java.util.List;

public interface UserDao {
    List<ListAllUserEntry> listAll(String username,
                                   String email,
                                   String enable,
                                   String usernameExact,
                                   String firstName,
                                   String lastName,
                                   String refName,
                                   String phone,
                                   String address,
                                   int page,
                                   int size);
}
