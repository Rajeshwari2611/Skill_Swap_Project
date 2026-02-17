-- Create database
CREATE DATABASE skillswapdb;

-- Use database
USE skillswapdb;

-- Users table
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL,
    name VARCHAR(100)
);

-- Insert sample user
CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100),
  email VARCHAR(150) UNIQUE,
  password VARCHAR(255),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  phone VARCHAR(20),
  location VARCHAR(100),
  skills VARCHAR(255),
  about TEXT
);

-- Services table
CREATE TABLE services (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255)
);

-- Insert sample services
INSERT INTO services (name, description) VALUES ('Web Design', 'Website development services');
INSERT INTO services (name, description) VALUES ('Graphic Design', 'Logo and banner design');


INSERT INTO users (name, email, password, phone, location, skills, about)
VALUES (
  'Rajeshwari Lakhe', 
  'rajeshwari@example.com', 
  '12345', 
  '9876543210', 
  'Mumbai', 
  'Java, Python, Web Development', 
  'I am a student learning Java and building the SkillSwap project.'
);

