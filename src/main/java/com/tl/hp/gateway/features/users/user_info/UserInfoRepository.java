package com.tl.hp.gateway.features.users.user_info;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserInfoRepository extends JpaRepository<UserInfo, String> {
    @Query(value = "select aui.* " +
            "from auth_user_info aui " +
            "         inner join auth_users au on aui.auth_user_id = au.id " +
            "where au.username = :username", nativeQuery = true)
    Optional<UserInfo> findByUsername(String username);
}
