-- ========================================================
-- Smart Quiz Management System Database Schema Script
-- Database Name: smartquizdb
-- Target DB Server: MySQL 5.7+ / 8.0+
-- ========================================================

CREATE DATABASE IF NOT EXISTS `smartquizdb` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `smartquizdb`;

-- 1. USERS TABLE
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `roll_no` VARCHAR(50) NULL,
    `name` VARCHAR(100) NOT NULL,
    `email` VARCHAR(100) NOT NULL UNIQUE,
    `password` VARCHAR(100) NOT NULL,
    `role` VARCHAR(20) NOT NULL DEFAULT 'student', -- 'student', 'teacher', 'admin'
    `academic_year` VARCHAR(50) NULL,             -- 'First Year', 'Second Year', 'Third Year', etc.
    `academic_major` VARCHAR(50) NULL,            -- 'IST', 'CE', 'ECE', 'PrE', 'AME'
    `department` VARCHAR(100) NULL,               -- e.g. 'IST Department'
    `status` VARCHAR(20) NOT NULL DEFAULT 'approved', -- 'approved', 'pending', 'suspended'
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 2. QUIZZES TABLE
DROP TABLE IF EXISTS `quizzes`;
CREATE TABLE `quizzes` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `title` VARCHAR(255) NOT NULL,
    `category` VARCHAR(50) NULL,                  -- 'public', 'graded'
    `target_year` VARCHAR(50) NULL,               -- 'All', 'Third Year', etc.
    `target_major` VARCHAR(50) NULL,              -- 'Public Practice', 'IST', 'CE', etc.
    `subject_name` VARCHAR(100) NULL,             -- e.g. 'Database Management System'
    `access_code` VARCHAR(20) NULL,               -- 6-digit access code for graded exams
    `overall_time` INT DEFAULT 10,                -- total quiz time in minutes
    `question_time` INT DEFAULT 30,               -- time limit per question in seconds
    `start_time` VARCHAR(50) NULL,                -- Exam start date/time
    `end_time` VARCHAR(50) NULL,                  -- Exam end date/time
    `teacher_name` VARCHAR(100) NULL DEFAULT 'Faculty Instructor',
    `is_public` BOOLEAN DEFAULT TRUE,             -- true for public practice, false for official exams
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 3. QUESTIONS TABLE
DROP TABLE IF EXISTS `questions`;
CREATE TABLE `questions` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `quiz_id` INT NOT NULL,
    `type` VARCHAR(20) NOT NULL DEFAULT 'mcq',    -- 'mcq', 'tf', 'blank'
    `question_text` TEXT NOT NULL,
    `choices_json` TEXT NULL,                     -- JSON array of choices for MCQ/TF
    `correct_answer` TEXT NOT NULL,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT `fk_questions_quiz` FOREIGN KEY (`quiz_id`) REFERENCES `quizzes`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 4. QUIZ ATTEMPTS TABLE
DROP TABLE IF EXISTS `quiz_attempts`;
CREATE TABLE `quiz_attempts` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `quiz_id` INT NOT NULL,
    `student_roll` VARCHAR(50) NOT NULL,
    `student_name` VARCHAR(100) NOT NULL,
    `score` INT NOT NULL DEFAULT 0,
    `total` INT NOT NULL DEFAULT 0,
    `status` VARCHAR(50) NOT NULL DEFAULT 'submitted',
    `submitted_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT `fk_attempts_quiz` FOREIGN KEY (`quiz_id`) REFERENCES `quizzes`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 5. CHAT MESSAGES TABLE
DROP TABLE IF EXISTS `chat_messages`;
CREATE TABLE `chat_messages` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `sender_name` VARCHAR(100) NOT NULL,
    `sender_role` VARCHAR(20) NOT NULL DEFAULT 'student',
    `message` TEXT NOT NULL,
    `is_announcement` BOOLEAN DEFAULT FALSE,
    `is_pinned` BOOLEAN DEFAULT FALSE,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ========================================================
-- INITIAL SEED DATA
-- ========================================================

-- Seed Admin Account
INSERT INTO `users` (`roll_no`, `name`, `email`, `password`, `role`, `academic_year`, `academic_major`, `department`, `status`) VALUES
('ADMIN-01', 'System Admin', 'admin@smartquiz.com', 'admin123', 'admin', NULL, NULL, 'System Administration', 'approved');

-- Seed Teacher Accounts
INSERT INTO `users` (`roll_no`, `name`, `email`, `password`, `role`, `academic_year`, `academic_major`, `department`, `status`) VALUES
(NULL, 'Prof. Myat', 'teacher@smartquiz.com', 'teacher123', 'teacher', NULL, NULL, 'IST Department', 'approved'),
(NULL, 'Daw Saw Myat', 'teacher2@smartquiz.com', 'teacher123', 'teacher', NULL, NULL, 'CE Department', 'approved');

-- Seed Student Accounts
INSERT INTO `users` (`roll_no`, `name`, `email`, `password`, `role`, `academic_year`, `academic_major`, `department`, `status`) VALUES
('3IST-101', 'John Smith', 'john@mail.com', 'std123', 'student', 'Third Year', 'IST', 'Faculty of IST', 'approved'),
('3CE-102', 'Alice Wong', 'alice@mail.com', 'std123', 'student', 'Third Year', 'CE', 'Faculty of CE', 'approved'),
('4ECE-103', 'Robert Lee', 'robert@mail.com', 'std123', 'student', 'Fourth Year', 'ECE', 'Faculty of ECE', 'pending');

-- Seed Sample Practice Quizzes
INSERT INTO `quizzes` (`id`, `title`, `category`, `target_year`, `target_major`, `subject_name`, `access_code`, `overall_time`, `question_time`, `start_time`, `end_time`, `teacher_name`, `is_public`) VALUES
(1, 'General Knowledge Practice', 'public', 'All', 'Public Practice', 'General Knowledge', NULL, 10, 30, NULL, NULL, 'System', TRUE),
(2, 'C Programming Practice', 'public', 'All', 'Public Practice', 'C Programming', NULL, 10, 30, NULL, NULL, 'System', TRUE),
(3, 'Computer Architecture & Organization', 'public', 'All', 'Public Practice', 'Computer Architecture', NULL, 10, 30, NULL, NULL, 'System', TRUE),
(4, 'Data & Computer Communication', 'public', 'All', 'Public Practice', 'Data Communication', NULL, 10, 30, NULL, NULL, 'System', TRUE),
(5, 'Java Programming Practice', 'public', 'All', 'Public Practice', 'Java Programming', NULL, 10, 30, NULL, NULL, 'System', TRUE),
(6, 'Compiling Techniques Practice', 'public', 'All', 'Public Practice', 'Compiling Techniques', NULL, 10, 30, NULL, NULL, 'System', TRUE),
(7, 'Database Management System (DBMS)', 'public', 'All', 'Public Practice', 'Database Management System', NULL, 10, 30, NULL, NULL, 'System', TRUE),
(8, 'Operating System (OS) Practice', 'public', 'All', 'Public Practice', 'Operating System', NULL, 10, 30, NULL, NULL, 'System', TRUE),
(9, 'Professional English Practice', 'public', 'All', 'Public Practice', 'English', NULL, 10, 30, NULL, NULL, 'System', TRUE),
(10, 'Web Development (HTML, CSS, JS)', 'public', 'All', 'Public Practice', 'Web Development', NULL, 10, 30, NULL, NULL, 'System', TRUE),
(11, 'Data Structures & Algorithms (DSA)', 'public', 'All', 'Public Practice', 'Data Structures and Algorithms', NULL, 10, 30, NULL, NULL, 'System', TRUE),
(12, 'Computer Science Fundamentals', 'public', 'All', 'Public Practice', 'Computer Science Fundamentals', NULL, 10, 30, NULL, NULL, 'System', TRUE);

-- Seed Sample Graded Quiz
INSERT INTO `quizzes` (`id`, `title`, `category`, `target_year`, `target_major`, `subject_name`, `access_code`, `overall_time`, `question_time`, `start_time`, `end_time`, `teacher_name`, `is_public`) VALUES
(102, 'Database Management System Midterm Exam', 'graded', 'Third Year', 'IST', 'Database Management System', '849201', 10, 30, '2026-08-01T08:00', '2026-08-15T23:59', 'Prof. Myat', FALSE);

-- Seed Questions for Quiz 1 (General Knowledge)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(1, 'mcq', 'What is the capital city of Myanmar?', '["Yangon", "Mandalay", "Naypyidaw", "Bago"]', 'Naypyidaw'),
(1, 'tf', 'Pacific Ocean is the largest ocean on Earth.', '["True", "False"]', 'True'),
(1, 'blank', 'What is the capital city of Japan?', NULL, 'Tokyo'),
(1, 'mcq', 'Which planet is the largest in our solar system?', '["Earth", "Jupiter", "Mars", "Venus"]', 'Jupiter'),
(1, 'tf', 'Australia is both a continent and a country.', '["True", "False"]', 'True');

-- Seed Questions for Quiz 2 (C Programming)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(2, 'mcq', 'Which operator gets the memory address of a variable in C?', '["&", "*", "%", "#"]', '&'),
(2, 'tf', 'C is an object-oriented programming language.', '["True", "False"]', 'False'),
(2, 'blank', 'Which function prints text to standard output in C?', NULL, 'printf');

-- Seed Questions for Quiz 5 (Java Programming)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(5, 'mcq', 'What converts Java bytecode to machine code?', '["JVM", "JDK", "JRE", "Compiler"]', 'JVM'),
(5, 'tf', 'Java supports multiple inheritance through classes.', '["True", "False"]', 'False'),
(5, 'blank', 'Which keyword is used to inherit a class in Java?', NULL, 'extends');

-- Seed Questions for Quiz 102 (DBMS Midterm Exam)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(102, 'mcq', 'What does SQL stand for?', '["Structured Query Language", "Sequential Query Logic", "System Query Language", "Standard Question List"]', 'Structured Query Language'),
(102, 'tf', 'Primary Key can contain NULL values.', '["True", "False"]', 'False'),
(102, 'blank', 'Which SQL command is used to retrieve data from a table?', NULL, 'SELECT');

-- Seed Quiz Attempt
INSERT INTO `quiz_attempts` (`quiz_id`, `student_roll`, `student_name`, `score`, `total`, `status`) VALUES
(102, '3IST-101', 'John Smith', 3, 3, 'submitted');

-- Seed Community Chat Messages
INSERT INTO `chat_messages` (`sender_name`, `sender_role`, `message`, `is_announcement`, `is_pinned`) VALUES
('System Admin', 'admin', 'Welcome to Smart Quiz System Community Hub! Official exam updates and schedule changes will be announced here.', TRUE, TRUE),
('Prof. Myat', 'teacher', 'Attention 3rd Year IST students: The DBMS exam code is 849201. Make sure to complete it before August 15.', FALSE, FALSE),
('John Smith', 'student', 'Thank you Professor! Are practice quizzes open for unlimited attempts?', FALSE, FALSE);
