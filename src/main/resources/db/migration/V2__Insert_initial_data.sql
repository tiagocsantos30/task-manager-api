INSERT INTO profiles (name, description)
SELECT 'ADMIN', 'Administrador do sistema'
WHERE NOT EXISTS (SELECT 1 FROM profiles WHERE name = 'ADMIN');

INSERT INTO profiles (name, description)
SELECT 'USER', 'Usuário padrão'
WHERE NOT EXISTS (SELECT 1 FROM profiles WHERE name = 'USER');

INSERT INTO users (
    username,
    email,
    password,
    first_name,
    last_name,
    profile_id
) SELECT
    'master',
    'master@taskmanager.com',
    '$2a$10$N9qo8uLOickgx2ZMRZoMy.MS7YPhYZKhS2W6snt4mV4.Z7WQJQcHy',
    'Master',
    'User',
    (SELECT id FROM profiles WHERE name = 'ADMIN')
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'master');