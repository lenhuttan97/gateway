package com.tl.hp.gateway.features.users;

import com.tl.hp.gateway.common.enums.UserRole;
import com.tl.hp.gateway.features.users.dto.entry.ListAllUserEntry;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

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
        query = """
                select u.id,
                       u.username,
                       u.email,
                       u.is_enable    as enable,
                       aui.first_name as firstName,
                       aui.last_name  as lastName,
                       aui.refer_name as refName,
                       aui.phone      as phone,
                       aui.address    as address,
                       aui.language,
                       aui.theme,
                       u.created_at   as createdAt,
                       u.last_login   as lastLogin
                from auth_users u
                         inner join auth_user_info aui on u.id = aui.auth_user_id
                where (:username = '' or u.username ilike concat('%', :username, '%'))
                  and (:usernameExact = '' or u.username = :usernameExact)
                  and (:email = '' or u.email ilike concat('%', :email, '%'))
                  and (:isEnable = '' or cast(u.is_enable as varchar) = :isEnable)
                  and (:firstName = '' or aui.first_name ilike concat('%', :firstName, '%'))
                  and (:lastName = '' or aui.last_name ilike concat('%', :lastName, '%'))
                  and (:refName = '' or aui.refer_name ilike concat('%', :refName, '%'))
                  and (:phone = '' or aui.phone ilike concat('%', :phone, '%'))
                  and (:address = '' or aui.address ilike concat('%', :address, '%'))
                order by u.username asc
                offset :page rows fetch next :size rows only
                """,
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
                        @ColumnResult(name = "enable", type = Boolean.class),
                        @ColumnResult(name = "firstName", type = String.class),
                        @ColumnResult(name = "lastName", type = String.class),
                        @ColumnResult(name = "refName", type = String.class),
                        @ColumnResult(name = "phone", type = String.class),
                        @ColumnResult(name = "address", type = String.class),
                        @ColumnResult(name = "language", type = String.class),
                        @ColumnResult(name = "theme", type = String.class),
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

    @Column(name = "last_login")
    Instant lastLogin;

    @CreationTimestamp
    @Column(name = "created_at")
    Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    Instant updatedAt;
}
