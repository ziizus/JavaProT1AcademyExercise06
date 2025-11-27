INSERT INTO users (username)
VALUES ('Администратор'),
       ('Пользователь'),
       ('Тестировщик') ON CONFLICT (username) DO NOTHING;