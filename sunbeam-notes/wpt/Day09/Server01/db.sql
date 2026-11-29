DROP DATABASE IF EXISTS kdac_db;

CREATE DATABASE kdac_db;

USE kdac_db;

CREATE TABLE users(
    uid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    email VARCHAR(50),
    password VARCHAR(100),
    mobile CHAR(10)
);

INSERT INTO users(name,email,password,mobile) VALUES('Anil','anil@gmail.com','anil','9876543210');
INSERT INTO users(name,email,password,mobile) VALUES('Mukesh','mukesh@gmail.com','mukesh','8976543210');
INSERT INTO users(name,email,password,mobile) VALUES('Ramesh','ramesh@gmail.com','ramesh','7896543210');

CREATE TABLE products(
    pid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    price DECIMAL(7,2)
);



SELECT * FROM users;