package com.tl.hp.gateway.features.user_files;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserFileRepository extends JpaRepository<UserFile, String> {
    @Query(value = "select auf.* " +
            "from auth_user_files auf " +
            "         inner join auth_user_info aui on auf.auth_user_info_id = aui.id " +
            "         inner join auth_users au on aui.auth_user_id = au.id " +
            "where au.username = :username " +
            "  and auf.id = :id", nativeQuery = true)
    Optional<UserFile> findBy(String username, String id);

    @Query(value = "select auf.* " +
            "from auth_user_files auf " +
            "         inner join auth_user_info aui on auf.auth_user_info_id = aui.id " +
            "         inner join auth_users au on aui.auth_user_id = au.id " +
            "where au.username = :username " +
            "  and (:fileType is null or auf.type = :fileType) " +
            "  and (:fileContentType is null or auf.file_type = :fileContentType) " +
            "order by auf.created_at desc ", nativeQuery = true)
    Page<UserFile> findAllBy(Pageable pageable,
                             String username,
                             String fileType,
                             String fileContentType);

    @Query(value = """
            select auf.*
            from auth_user_files auf
                     inner join auth_user_info aui on auf.auth_user_info_id = aui.id
                     inner join auth_users au on aui.auth_user_id = au.id
            where au.username = :username
              and auf.is_active is true
            """, nativeQuery = true)
    List<UserFile> findActiveBy(String username);

    @Transactional
    @Modifying
    @Query(value = "update auth_user_files auf " +
            "set is_active = :isActive " +
            "from auth_user_info aui " +
            "         inner join auth_users au on aui.auth_user_id = au.id " +
            "where auf.auth_user_info_id = aui.id " +
            "  and au.username = :username " +
            "  and auf.type = :type " +
            "  and (:id = '' or auf.id = :id)", nativeQuery = true)
    void updateActiveBy(String username, String type, String id, Boolean isActive);


    @Query(value = "select count(auf.*) " +
            "from auth_user_files auf " +
            "         inner join auth_user_info aui on auf.auth_user_info_id = aui.id " +
            "         inner join auth_users au on aui.auth_user_id = au.id " +
            "where au.username = :username", nativeQuery = true)
    int countBy(String username);
}
