CREATE DATABASE JDBC_DEMO;
USE JDBC_DEMO;
CREATE TABLE users(
id INT PRIMARY KEY,
name VARCHAR(50),
age INT);
INSERT INTO users(id, name, age)
VALUES
(1, "Sree", 22),
(2, "Akshay", 23),
(3, "Midhi", 23);
