package com.tl.hp.gateway.features.user_files;

import com.tl.hp.gateway.features.user_files.common.FileContentType;
import com.tl.hp.gateway.features.user_files.common.FileType;
import com.tl.hp.gateway.features.users.user_info.UserInfo;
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
@Table(name = "auth_user_files")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserFile {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    @ManyToOne
    @JoinColumn(name = "auth_user_info_id")
    UserInfo userInfo;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    FileType type;

    @Column(name = "is_active", columnDefinition = "BOOLEAN DEFAULT false")
    Boolean isActive;

    @Column(name = "file_path")
    String filePath;

    @Column(name = "file_name")
    String fileName;

    @Enumerated(EnumType.STRING)
    @Column(name = "file_type")
    FileContentType fileType;

    @Column(name = "share_token")
    String shareToken;

    @Column(name = "share_id")
    String shareId;

    @CreationTimestamp
    @Column(name = "created_at")
    Instant createdAt;

    @CreationTimestamp
    @Column(name = "updated_at")
    Instant updatedAt;
}
