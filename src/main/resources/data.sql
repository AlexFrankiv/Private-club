DELETE FROM users;

INSERT INTO users (id, first_name, last_name, email) VALUES (gen_random_uuid(), 'Anton', 'Ivanov', 'alex@mail.ru');
INSERT INTO users (id, first_name, last_name, email) VALUES (gen_random_uuid(), 'Alex', 'Smirnov', 'smirnn@gmail.com');
INSERT INTO users (id, first_name, last_name, email) VALUES (gen_random_uuid(), 'Ilya', 'Sobolev', 'avatar@mail.ru');