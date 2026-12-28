INSERT INTO users (username, password_hash, enabled)
VALUES (
    'admin',
    '$2a$12$.EtErKetJYFZcRcH.9FiiOREQerRzgsF9S69ns60W5KBwfrOqV8rG',
    TRUE
);

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id
FROM users u
JOIN roles r ON r.name = 'ROLE_ADMIN'
WHERE u.username = 'admin';