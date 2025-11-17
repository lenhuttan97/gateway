package com.tl.hp.gateway.features.users.dao;

import com.tl.hp.gateway.features.users.dto.entry.ListAllUserEntry;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class UserDaoImpl implements UserDao {
    @Autowired
    private EntityManager entityManager;

    @Override
    public List<ListAllUserEntry> listAll(String username, String email, String enable, String usernameExact,
                                          String firstName, String lastName, String refName, String phone, String address,
                                          int page, int size) {
        return Collections.checkedList(entityManager.createNamedQuery("listAll")
                .setParameter("username", username)
                .setParameter("email", email)
                .setParameter("isEnable", enable)
                .setParameter("usernameExact", usernameExact)
                .setParameter("firstName", firstName)
                .setParameter("lastName", lastName)
                .setParameter("refName", refName)
                .setParameter("phone", phone)
                .setParameter("address", address)
                .setParameter("page", page)
                .setParameter("size", size)
                .getResultList(), ListAllUserEntry.class);
    }
}
