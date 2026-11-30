CREATE DATABASE college_db;

USE college_db;

CREATE TABLE students (
    student_id INT,
    student_name VARCHAR(100),
    age INT,
    department VARCHAR(50),
    marks DOUBLE
);

INSERT INTO students VALUES
(101, 'Ravi', 20, 'CSE', 85.5);

SELECT * FROM students
WHERE marks > 75;

UPDATE students
SET marks = 90.5
WHERE student_id = 101;