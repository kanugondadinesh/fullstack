CREATE DATABASE student_db;
USE student_db;
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    department VARCHAR(50),
    age INT,
    marks DECIMAL(5,2)
);
INSERT INTO students (student_name, email, department, age, marks) VALUES
('Dinesh', 'dinesh@example.com', 'CSE-AI', 20, 88.50),
('Arjun', 'arjun@example.com', 'CSE', 21, 82.00),
('Priya', 'priya@example.com', 'ECE', 20, 91.25),
('Kiran', 'kiran@example.com', 'IT', 22, 76.40),
('Sneha', 'sneha@example.com', 'CSE-AI', 20, 94.00),
('Rahul', 'rahul@example.com', 'EEE', 21, 79.80),
('Ananya', 'ananya@example.com', 'CSE', 19, 89.60),
('Vikram', 'vikram@example.com', 'MECH', 22, 74.50),
('Pooja', 'pooja@example.com', 'IT', 20, 85.75),
('Karthik', 'karthik@example.com', 'ECE', 21, 81.30);
SELECT * FROM students;