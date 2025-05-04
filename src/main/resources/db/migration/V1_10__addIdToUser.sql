ALTER TABLE users ADD COLUMN id VARCHAR(36);

UPDATE users
SET id = CASE username
    WHEN 'admin' THEN '8e0cf009-b605-4d0e-8480-f0311a1c8283'
    WHEN 'user'  THEN '634a7306-fccf-402f-89eb-cb24d614b081'
END;

ALTER TABLE users ALTER COLUMN id SET NOT NULL;

ALTER TABLE users DROP CONSTRAINT users_pkey;

ALTER TABLE users ADD CONSTRAINT users_pkey PRIMARY KEY (id);

-- 6. Модифицируем таблицу user_roles
ALTER TABLE user_roles ADD COLUMN user_id VARCHAR(36);

UPDATE user_roles ur
SET user_id = u.id
FROM users u
WHERE ur.username = u.username;

ALTER TABLE user_roles ALTER COLUMN user_id SET NOT NULL;

ALTER TABLE user_roles DROP CONSTRAINT user_roles_username_fkey;

ALTER TABLE user_roles DROP CONSTRAINT user_roles_pkey;

ALTER TABLE user_roles DROP COLUMN username;

ALTER TABLE user_roles ADD CONSTRAINT user_roles_user_id_fkey
FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE;

ALTER TABLE user_roles ADD CONSTRAINT user_roles_pkey PRIMARY KEY (user_id, role);
