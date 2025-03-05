package com.tl.hp.gateway.features.users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    @Query(value = "select * " +
            "from users " +
            "where username = :username " +
            "and is_enable is true", nativeQuery = true)
    Optional<User> findByUsername(String username);


    @Query(value = "select count(*) > 0 " +
            "from users u " +
            "where u.username = :username", nativeQuery = true)
    Boolean isExistUsername(String username);

    @Query(value = "select count(*) > 0 " +
            "from users u " +
            "where u.email = :email", nativeQuery = true)
    Boolean isExistEmail(String email);
}
