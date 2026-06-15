CREATE DATABASE IF NOT EXISTS timetable_db;
USE timetable_db;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    role ENUM('ADMIN', 'TEACHER', 'STUDENT') NOT NULL,
    full_name VARCHAR(100) NOT NULL
);

CREATE TABLE teachers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT UNIQUE NOT NULL,
    department VARCHAR(100) NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE classrooms (
    id INT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(50) UNIQUE NOT NULL,
    capacity INT NOT NULL
);

CREATE TABLE courses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    course_code VARCHAR(20) UNIQUE NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    semester VARCHAR(20) NOT NULL
);

CREATE TABLE timetable_slots (
    id INT AUTO_INCREMENT PRIMARY KEY,
    day_of_week ENUM('Friday', 'Saturday', 'Sunday', 'Monday', 'Tuesday') NOT NULL,
    time_slot ENUM('09:00-10:00', '10:00-11:00', '11:00-12:00', '12:00-13:00', '14:00-15:00', '15:00-16:00') NOT NULL,
    course_id INT NOT NULL,
    teacher_id INT NOT NULL,
    classroom_id INT NOT NULL,
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE,
    FOREIGN KEY (teacher_id) REFERENCES teachers(id) ON DELETE CASCADE,
    FOREIGN KEY (classroom_id) REFERENCES classrooms(id) ON DELETE CASCADE,
    UNIQUE KEY unique_schedule_constraint (day_of_week, time_slot, classroom_id),
    UNIQUE KEY unique_teacher_constraint (day_of_week, time_slot, teacher_id)
);

-- Seed Initial Users (Passwords kept simple for school demonstration baseline)
INSERT INTO users (username, password, role, full_name) VALUES 
('admin', 'admin123', 'ADMIN', 'System Administrator'),
('teacher1', 'teacher123', 'TEACHER', 'Dr. Alan Turing'),
('teacher2', 'teacher123', 'TEACHER', 'Prof. Grace Hopper'),
('student1', 'student123', 'STUDENT', 'John Doe');

-- Map seed profiles to sub-tables
INSERT INTO teachers (user_id, department) VALUES 
(2, 'Computer Science'),
(3, 'Data Engineering');

INSERT INTO classrooms (room_number, capacity) VALUES 
('Lab 301', 40),
('Room 402', 60);

INSERT INTO courses (course_code, course_name, semester) VALUES 
('CSE-101', 'Introduction to Java', 'Semester 1'),
('CSE-202', 'Database Systems', 'Semester 3');




USE timetable_db;
SELECT * FROM users;