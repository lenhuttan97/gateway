package com.tl.hp.gateway.features.users.user_info;

import com.tl.hp.gateway.common.enums.UserLanguage;
import com.tl.hp.gateway.common.enums.UserTheme;
import com.tl.hp.gateway.features.users.User;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "auth_user_info")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    @OneToOne
    @JoinColumn(name = "auth_user_id")
    User user;

    @Column(name = "first_name")
    String firstName;

    @Column(name = "last_name")
    String lastName;

    @Column(name = "refer_name")
    String referName;

    @Column(name = "phone")
    String phone;

    @Column(name = "address")
    String address;

    @Enumerated(EnumType.STRING)
    @Column(name = "language")
    UserLanguage language;

    @Enumerated(EnumType.STRING)
    @Column(name = "theme")
    UserTheme theme;

    @CreationTimestamp
    @Column(name = "created_at")
    Instant createdAt;

    @CreationTimestamp
    @Column(name = "updated_at")
    Instant updatedAt;
}
