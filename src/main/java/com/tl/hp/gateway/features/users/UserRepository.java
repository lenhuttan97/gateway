package com.tl.hp.gateway.features.users;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    @Query(value = "select * " +
            "from auth_users " +
            "where username = :username " +
            "and is_enable is true", nativeQuery = true)
    Optional<User> findByUsername(String username);


    @Query(value = "select count(*) > 0 " +
            "from auth_users u " +
            "where u.username = :username", nativeQuery = true)
    Boolean isExistUsername(String username);

    @Query(value = "select count(*) > 0 " +
            "from auth_users u " +
            "where u.email = :email", nativeQuery = true)
    Boolean isExistEmail(String email);

    @Query(value = "select  " +
            " count(*) " +
            "from auth_users u  " +
            "where (:username = '' or u.username ilike concat('%', :username, '%')) " +
            "and (:nickname = '' or u.nickname ilike concat('%', :nickname, '%')) " +
            "and (:email = '' or u.email ilike concat('%', :email, '%')) " +
            "and (:isEnable = '' or cast(u.is_enable as varchar) = :isEnable) " , nativeQuery = true)
    Integer total(String username,
                  String nickname,
                  String email,
                  String isEnable);

    @Transactional
    @Modifying
    @Query(value = "update auth_users  " +
            "set last_login = now() " +
            "where username = :username", nativeQuery = true)
    void updateLastLogin(String username);
}
