package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.enums.UserRole;
import com.tl.hp.gateway.features.users.common.UserSetting;
import com.tl.hp.gateway.features.users.dto.entry.ListAllUserEntry;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "auth_users")
@FieldDefaults(level = AccessLevel.PRIVATE)
@NamedNativeQuery(
        name = "listAll",
        query = "select " +
                "u.id, " +
                "u.username, " +
                "u.nickname, " +
                "u.email, " +
                "u.is_enable as enable," +
                "u.created_at as createdAt, " +
                "u.last_login as lastLogin " +
                "from auth_users u " +
                "where (:username = '' or u.username ilike concat('%', :username, '%')) " +
                "and (:usernameExact = '' or u.username = :usernameExact) " +
                "and (:nickname = '' or u.nickname ilike concat('%', :nickname, '%')) " +
                "and (:email = '' or u.email ilike concat('%', :email, '%')) " +
                "and (:isEnable = '' or cast(u.is_enable as varchar) = :isEnable) " +
                "order by u.username asc " +
                "offset :page rows fetch next :size rows only",
        resultSetMapping = "Mapping.listAll"
)
@SqlResultSetMapping(
        name = "Mapping.listAll",
        classes = @ConstructorResult(
                targetClass = ListAllUserEntry.class,
                columns = {
                        @ColumnResult(name = "id", type = String.class),
                        @ColumnResult(name = "username", type = String.class),
                        @ColumnResult(name = "email", type = String.class),
                        @ColumnResult(name = "nickname", type = String.class),
                        @ColumnResult(name = "enable", type = Boolean.class),
                        @ColumnResult(name = "createdAt", type = Instant.class),
                        @ColumnResult(name = "lastLogin", type = Instant.class)
                }
        )
)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    @Column(name = "username", unique = true)
    String username;

    @Column(name = "password")
    String password;

    @Column(name = "email")
    String email;

    @Builder.Default
    @Column(name = "is_enable")
    Boolean isEnable = true;

    @Enumerated(EnumType.STRING)
    @Column(name = "roles")
    List<UserRole> roles;

    @Column(name = "nickname")
    String nickname;

    @Builder.Default
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "setting", columnDefinition = "jsonb")
    UserSetting userSetting = new UserSetting();

    @Column(name = "last_login")
    Instant lastLogin;

    @CreationTimestamp
    @Column(name = "created_at")
    Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    Instant updatedAt;
}
