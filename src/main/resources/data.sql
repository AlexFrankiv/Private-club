DELETE FROM qr_codes;
DELETE FROM users;

INSERT INTO users (id, first_name, last_name, email) VALUES ('a1b2c3d4-e5f6-7890-abcd-ef1234567890', 'Anton', 'Ivanov', 'alex@mail.ru');
INSERT INTO users (id, first_name, last_name, email) VALUES ('b2c3d4e5-f6a7-8901-bcde-f12345678901', 'Alex', 'Smirnov', 'smirnn@gmail.com');
INSERT INTO users (id, first_name, last_name, email) VALUES ('c3d4e5f6-a7b8-9012-cdef-123456789012', 'Ilya', 'Sobolev', 'avatar@mail.ru');

INSERT INTO qr_codes (id, user_id, created_at, is_used)
VALUES (gen_random_uuid(), 'a1b2c3d4-e5f6-7890-abcd-ef1234567890', now(), false);

INSERT INTO qr_codes (id, user_id, created_at, is_used)
VALUES (gen_random_uuid(), 'b2c3d4e5-f6a7-8901-bcde-f12345678901', now(), false);

INSERT INTO qr_codes (id, user_id, created_at, is_used)
VALUES (gen_random_uuid(), 'c3d4e5f6-a7b8-9012-cdef-123456789012', now(), false);