insert into users (username, email, password, enabled)
    values ('admin', 'admin@example.com', '$2a$10$ZdwN/MDcAbSKgvkyhLt/ZeOvouASis5Z5GKDue7I7YWn2nGv6dGX6', true);
insert into user_roles (username, role)
    values ('admin', 'USER');
insert into user_roles (username, role)
    values ('admin', 'ADMIN');

insert into users (username, email, password, enabled)
    values ('user', 'user@example.com', '$2a$10$U3uB4h/1L4hrjKFzKHdhbe9NIMwun/98gs.NOhcQ/sT62misrr/SC', true);
insert into user_roles (username, role)
    values ('user', 'USER');
