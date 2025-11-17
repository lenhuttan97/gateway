INSERT INTO auth_users (id, username, "password", email, is_enable, roles, created_at, updated_at)
VALUES ('8d544fa8-2d38-4ffc-ad62-252e92c3c98a', 'user', 'f3wiqQzg88sxup1YDga7Wg==', 'user@gmail.com', true,
        '{ROLE_USER}', '2025-03-04 17:00:20.443', '2025-03-04 17:00:20.443'),
       ('9d544fa8-2d38-4ffc-ad62-252e92c3c98a', 'admin', 'ZCivwuqyJoVKGbknesnqNw==', 'admin@gmail.com', true,
        '{ROLE_ADMIN}', '2025-03-04 17:00:20.443', '2025-03-04 17:00:20.443');
INSERT INTO auth_user_info(id, auth_user_id, first_name, last_name, refer_name, phone, address, language, theme,
                           created_at, updated_at)
values ('1d544fa8-2d38-4ffc-ad62-252e92c3c98a', '8d544fa8-2d38-4ffc-ad62-252e92c3c98a', 'user',
        'user', 'user', '123456789', 'address', 'VI', 'LIGHT', '2025-03-04 17:00:20.443', '2025-03-04 17:00:20.443'),
       ('2d544fa8-2d38-4ffc-ad62-252e92c3c98a', '9d544fa8-2d38-4ffc-ad62-252e92c3c98a', 'admin',
        'admin', 'admin', '987654321', 'address', 'VI', 'LIGHT', '2025-03-04 17:00:20.443', '2025-03-04 17:00:20.443');
insert into auth_user_files(id, auth_user_info_id, type, file_path, file_name, file_type, created_at, updated_at, is_active)
values ('3d544fa8-2d38-4ffc-ad62-252e92c3c98a', '1d544fa8-2d38-4ffc-ad62-252e92c3c98a', 'AVATAR', 'Users', 'test.jpg',
        'IMAGE', '2025-03-04 17:00:20.443', '2025-03-04 17:00:20.443', false),
       ('4d544fa8-2d38-4ffc-ad62-252e92c3c98a', '1d544fa8-2d38-4ffc-ad62-252e92c3c98a', 'AVATAR', 'Users', 'test_1.jpg',
        'IMAGE', '2025-03-04 18:00:20.443', '2025-03-04 18:00:20.443', true),
       ('5d544fa8-2d38-4ffc-ad62-252e92c3c98a', '1d544fa8-2d38-4ffc-ad62-252e92c3c98a', 'BACKGROUND', 'Users', 'test_1.jpg',
        'VIDEO', '2025-03-04 17:00:20.443', '2025-03-04 17:00:20.443', true);
