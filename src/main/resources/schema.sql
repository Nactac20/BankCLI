CREATE TABLE IF NOT EXISTS owners (
    id BIGSERIAL PRIMARY KEY,
    owner_name VARCHAR(255) NOT NULL,
    owner_birthDate DATE NOT NULL
    );

CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    owner_id BIGINT REFERENCES owners(id)
    );

CREATE TABLE IF NOT EXISTS kitties (
    id BIGSERIAL PRIMARY KEY,
    kittik_name VARCHAR(255) NOT NULL,
    kittik_birthday DATE NOT NULL,
    kittik_breed VARCHAR(255) NOT NULL,
    kittik_color VARCHAR(255) NOT NULL,
    owner_id BIGINT REFERENCES owners(id)
    );

CREATE TABLE IF NOT EXISTS friendships (
    id BIGSERIAL PRIMARY KEY,
    kitties_id BIGINT NOT NULL REFERENCES kitties(id),
    friend_id BIGINT NOT NULL REFERENCES kitties(id)
    );