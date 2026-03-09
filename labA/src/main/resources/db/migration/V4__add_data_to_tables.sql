INSERT INTO countries(name, continent) VALUES ('North Macedonia', 'Europe');
INSERT INTO countries(name, continent) VALUES ('Serbia', 'Europe');

INSERT INTO authors(created_at, updated_at, name, surname, country_id) VALUES (now(), now(), 'Mladen', 'Jovanovski', 1);
INSERT INTO authors(created_at, updated_at, name, surname, country_id) VALUES (now(), now(), 'Ivan', 'Ivanovski', 2);

INSERT INTO books(created_at, updated_at, name, category, author_id, state, available_copies) VALUES (now(), now(), 'Lord of the Rings', 'FANTASY', 1, 'GOOD', 10);
INSERT INTO books(created_at, updated_at, name, category, author_id, state, available_copies) VALUES (now(), now(), 'Game of thrones', 'FANTASY', 2, 'BAD', 1);