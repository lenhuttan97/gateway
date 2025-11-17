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

    @Query(value = """
            select count(*)
            from auth_users u
                     inner join auth_user_info aui on u.id = aui.auth_user_id
            where (:username = '' or u.username ilike concat('%', :username, '%'))
              and (:email = '' or u.email ilike concat('%', :email, '%'))
              and (:isEnable = '' or cast(u.is_enable as varchar) = :isEnable)
              and (:firstName = '' or aui.first_name ilike concat('%', :firstName, '%'))
              and (:lastName = '' or aui.last_name ilike concat('%', :lastName, '%'))
              and (:refName = '' or aui.refer_name ilike concat('%', :refName, '%'))
              and (:phone = '' or aui.phone ilike concat('%', :phone, '%'))
              and (:address = '' or aui.address ilike concat('%', :address, '%'))
            """, nativeQuery = true)
    Integer total(String username,
                  String email,
                  String isEnable,
                  String firstName,
                  String lastName,
                  String refName,
                  String phone,
                  String address);

    @Transactional
    @Modifying
    @Query(value = "update auth_users  " +
            "set last_login = now() " +
            "where username = :username", nativeQuery = true)
    void updateLastLogin(String username);
}
