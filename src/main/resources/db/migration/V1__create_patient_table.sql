CREATE TABLE patients(
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    age INTEGER,
    gender VARCHAR(20),
    phone VARCHAR(30),
    address VARCHAR(255)
);