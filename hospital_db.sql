CREATE DATABASE hospital_db;
USE hospital_db;

CREATE TABLE patients (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    disease VARCHAR(100)
);