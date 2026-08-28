-- ========================================================
-- Smart Quiz Management System Database Schema Script
-- Database Name: smartquizdb
-- Target DB Server: MySQL 5.7+ / 8.0+
-- ========================================================

CREATE DATABASE IF NOT EXISTS `smartquizdb` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `smartquizdb`;
SET FOREIGN_KEY_CHECKS = 0;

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
(1, 'tf', 'Australia is both a continent and a country.', '["True", "False"]', 'True'),
(1, 'mcq', 'Which chemical element has the symbol O?', '["Gold", "Oxygen", "Osmium", "Silver"]', 'Oxygen'),
(1, 'blank', 'What is the longest river in the world?', NULL, 'Nile'),
(1, 'mcq', 'How many days are in a standard non-leap year?', '["365", "366", "360", "350"]', '365'),
(1, 'tf', 'Sound travels faster in air than in water.', '["True", "False"]', 'False'),
(1, 'blank', 'What is 10 multiplied by 10?', NULL, '100');

-- Seed Questions for Quiz 2 (C Programming)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(2, 'mcq', 'Which operator gets the memory address of a variable in C?', '["&", "*", "%", "#"]', '&'),
(2, 'tf', 'C is an object-oriented programming language.', '["True", "False"]', 'False'),
(2, 'blank', 'Which function prints text to standard output in C?', NULL, 'printf'),
(2, 'mcq', 'What is the default return type of main() in C?', '["void", "int", "float", "char"]', 'int'),
(2, 'tf', 'Pointers store the memory address of another variable.', '["True", "False"]', 'True'),
(2, 'mcq', 'Which keyword is used to declare a constant in C?', '["final", "const", "static", "define"]', 'const'),
(2, 'blank', 'What header file is required for stdio functions in C?', NULL, 'stdio.h'),
(2, 'mcq', 'What is the size of int data type in standard 32-bit compiler?', '["2 bytes", "4 bytes", "8 bytes", "1 byte"]', '4 bytes'),
(2, 'tf', 'Arrays in C are zero-indexed.', '["True", "False"]', 'True'),
(2, 'mcq', 'Which loop is guaranteed to execute at least once?', '["for", "while", "do-while", "foreach"]', 'do-while');

-- Seed Questions for Quiz 3 (Computer Architecture)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(3, 'mcq', 'What does CPU stand for?', '["Central Processing Unit", "Central Power Unit", "Computer Process Unit", "Core Processing Utility"]', 'Central Processing Unit'),
(3, 'tf', 'RAM is volatile memory.', '["True", "False"]', 'True'),
(3, 'blank', 'What fast memory sits between CPU and main RAM?', NULL, 'Cache'),
(3, 'mcq', 'Which register holds the memory address of next instruction?', '["Instruction Register", "Program Counter", "Accumulator", "Buffer Register"]', 'Program Counter'),
(3, 'tf', 'RISC stands for Reduced Instruction Set Computer.', '["True", "False"]', 'True'),
(3, 'mcq', 'Which bus transfers memory addresses from CPU to RAM?', '["Data Bus", "Address Bus", "Control Bus", "System Bus"]', 'Address Bus'),
(3, 'blank', 'Binary system uses base number ___.', NULL, '2'),
(3, 'mcq', 'ALU performs which types of operations?', '["Arithmetic & Logic", "Audio & Video", "Disk I/O", "Network Routing"]', 'Arithmetic & Logic'),
(3, 'tf', 'ROM loses its data when powered off.', '["True", "False"]', 'False'),
(3, 'mcq', 'What is pipelining in computer architecture?', '["Overlapping instruction execution", "Data compression", "Cooling system", "Power saving"]', 'Overlapping instruction execution');

-- Seed Questions for Quiz 4 (Data Communication)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(4, 'mcq', 'How many layers are in the OSI Model?', '["5", "6", "7", "4"]', '7'),
(4, 'tf', 'TCP is a connection-oriented protocol.', '["True", "False"]', 'True'),
(4, 'blank', 'What protocol resolves IP addresses to MAC addresses?', NULL, 'ARP'),
(4, 'mcq', 'What is the full form of IP in computer networks?', '["Internet Protocol", "Internal Process", "Interconnected Path", "Interface Protocol"]', 'Internet Protocol'),
(4, 'tf', 'UDP provides reliable connection with error checking.', '["True", "False"]', 'False'),
(4, 'mcq', 'Which device operates at Layer 3 (Network Layer)?', '["Hub", "Switch", "Router", "Repeater"]', 'Router'),
(4, 'blank', 'Standard HTTP port number is ___.', NULL, '80'),
(4, 'mcq', 'Which topology connects all nodes to a central hub?', '["Ring", "Star", "Bus", "Mesh"]', 'Star'),
(4, 'tf', 'IPv6 addresses are 128 bits long.', '["True", "False"]', 'True'),
(4, 'mcq', 'What does Bandwidth measure?', '["Data transfer capacity", "Network distance", "Server size", "Cable length"]', 'Data transfer capacity');

-- Seed Questions for Quiz 5 (Java Programming)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(5, 'mcq', 'What converts Java bytecode to machine code?', '["JVM", "JDK", "JRE", "Compiler"]', 'JVM'),
(5, 'tf', 'Java supports multiple inheritance through classes.', '["True", "False"]', 'False'),
(5, 'blank', 'Which keyword is used to inherit a class in Java?', NULL, 'extends'),
(5, 'mcq', 'Which collection class maintains unique elements in Java?', '["List", "Set", "Map", "ArrayList"]', 'Set'),
(5, 'tf', 'String objects in Java are immutable.', '["True", "False"]', 'True'),
(5, 'mcq', 'Which keyword prevents a method from being overridden?', '["static", "abstract", "final", "private"]', 'final'),
(5, 'blank', 'Java source code files have extension .___', NULL, 'java'),
(5, 'mcq', 'Which of these is NOT a primitive data type in Java?', '["int", "boolean", "String", "double"]', 'String'),
(5, 'tf', 'Garbage Collection automatically frees memory in Java.', '["True", "False"]', 'True'),
(5, 'mcq', 'Which block handles exceptions in Java?', '["try-catch", "do-while", "import", "package"]', 'try-catch');

-- Seed Questions for Quiz 6 (Compiling Techniques)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(6, 'mcq', 'What is the first phase of a compiler?', '["Lexical Analysis", "Syntax Analysis", "Semantic Analysis", "Code Generation"]', 'Lexical Analysis'),
(6, 'tf', 'Lexical analyzer converts source code into tokens.', '["True", "False"]', 'True'),
(6, 'blank', 'What tree structure is generated during syntax analysis?', NULL, 'Parse Tree'),
(6, 'mcq', 'Which tool generates lexical analyzers?', '["YACC", "LEX", "GCC", "GDB"]', 'LEX'),
(6, 'tf', 'Interpreters compile entire program before execution.', '["True", "False"]', 'False'),
(6, 'mcq', 'Symbol table manages what information?', '["Variable names & data types", "Disk files", "CPU speeds", "RAM allocation"]', 'Variable names & data types'),
(6, 'blank', 'Grammar with multiple parse trees for same string is ___', NULL, 'ambiguous'),
(6, 'mcq', 'What is intermediate code generation used for?', '["Machine independence", "Fast compilation", "Graphics", "Formatting"]', 'Machine independence'),
(6, 'tf', 'Dead code elimination is a compiler optimization technique.', '["True", "False"]', 'True'),
(6, 'mcq', 'Which parser reads input left-to-right constructing rightmost derivation?', '["LL Parser", "LR Parser", "Recursive Parser", "Shift Parser"]', 'LR Parser');

-- Seed Questions for Quiz 7 (Database Management System)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(7, 'mcq', 'What does SQL stand for?', '["Structured Query Language", "Sequential Query Logic", "System Query Language", "Standard Question List"]', 'Structured Query Language'),
(7, 'tf', 'Primary Key can contain NULL values.', '["True", "False"]', 'False'),
(7, 'blank', 'Which SQL command retrieves data from a table?', NULL, 'SELECT'),
(7, 'mcq', 'Which transaction property ensures all-or-nothing completion?', '["Atomicity", "Consistency", "Isolation", "Durability"]', 'Atomicity'),
(7, 'tf', 'Foreign key enforces referential integrity.', '["True", "False"]', 'True'),
(7, 'mcq', 'Which normal form eliminates partial dependency?', '["1NF", "2NF", "3NF", "BCNF"]', '2NF'),
(7, 'blank', 'Which SQL clause filters records after GROUP BY?', NULL, 'HAVING'),
(7, 'mcq', 'Which JOIN returns matching records from both tables?', '["LEFT JOIN", "INNER JOIN", "RIGHT JOIN", "FULL JOIN"]', 'INNER JOIN'),
(7, 'tf', 'MongoDB is a relational database.', '["True", "False"]', 'False'),
(7, 'mcq', 'Which command deletes all records without logging individual rows?', '["DELETE", "DROP", "TRUNCATE", "REMOVE"]', 'TRUNCATE');

-- Seed Questions for Quiz 8 (Operating System)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(8, 'mcq', 'What is the core program of an Operating System?', '["Kernel", "Shell", "Driver", "GUI"]', 'Kernel'),
(8, 'tf', 'Deadlock happens when processes wait indefinitely.', '["True", "False"]', 'True'),
(8, 'blank', 'What memory uses hard disk as virtual extension of RAM?', NULL, 'Virtual Memory'),
(8, 'mcq', 'Which scheduling algorithm is First-Come First-Served?', '["FCFS", "SJF", "Round Robin", "Priority"]', 'FCFS'),
(8, 'tf', 'Paging suffers from external fragmentation.', '["True", "False"]', 'False'),
(8, 'mcq', 'What is a lightweight process called?', '["Thread", "Task", "Daemon", "Fork"]', 'Thread'),
(8, 'blank', 'What system call creates a new process in Unix?', NULL, 'fork'),
(8, 'mcq', 'Which algorithm is used to avoid deadlocks?', '["Banker Algorithm", "Dijkstra Algorithm", "LRU Algorithm", "Round Robin"]', 'Banker Algorithm'),
(8, 'tf', 'Semaphores are used for process synchronization.', '["True", "False"]', 'True'),
(8, 'mcq', 'What causes thrashing in OS?', '["Excessive page swapping", "High CPU speed", "Virus attack", "Disk corruption"]', 'Excessive page swapping');

-- Seed Questions for Quiz 9 (Professional English)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(9, 'mcq', 'Identify synonym for "Efficient":', '["Productive", "Lazy", "Slow", "Clumsy"]', 'Productive'),
(9, 'tf', 'A resume should highlight relevant skills and achievements.', '["True", "False"]', 'True'),
(9, 'blank', 'Fill in blank: "Please find ___ my updated resume."', NULL, 'attached'),
(9, 'mcq', 'Formal salutation for business letter to unknown recipient?', '["Dear Sir/Madam,", "Hey buddy,", "Hi there,", "Hello friend,"]', 'Dear Sir/Madam,'),
(9, 'tf', '"Irregardless" is standard formal English word.', '["True", "False"]', 'False'),
(9, 'mcq', 'Antonym of "Transparent":', '["Opaque", "Clear", "Lucid", "Open"]', 'Opaque'),
(9, 'blank', 'Complete phrase: "Looking forward to ___ from you."', NULL, 'hearing'),
(9, 'mcq', 'Which word describes concise and clear writing?', '["Succinct", "Verbose", "Wordy", "Vague"]', 'Succinct'),
(9, 'tf', 'Proofreading is checking for errors before publishing.', '["True", "False"]', 'True'),
(9, 'mcq', 'What does ETA stand for in workplace communication?', '["Estimated Time of Arrival", "Exact Time Allocation", "Emergency Task", "Email Assistant"]', 'Estimated Time of Arrival');

-- Seed Questions for Quiz 10 (Web Development)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(10, 'mcq', 'Which HTML tag creates a hyper-link?', '["<a>", "<link>", "<href>", "<url>"]', '<a>'),
(10, 'tf', 'CSS stands for Cascading Style Sheets.', '["True", "False"]', 'True'),
(10, 'blank', 'Which JS keyword declares block-scoped constant?', NULL, 'const'),
(10, 'mcq', 'Which DOM method selects element by ID?', '["getElementById", "querySelector", "getElementsByClass", "getElement"]', 'getElementById'),
(10, 'tf', 'JavaScript is a statically typed language.', '["True", "False"]', 'False'),
(10, 'mcq', 'Which CSS property changes text color?', '["color", "font-color", "text-style", "background-color"]', 'color'),
(10, 'blank', 'What HTTP status code represents "Not Found"?', NULL, '404'),
(10, 'mcq', 'Which array method adds element to end of array in JS?', '["push()", "pop()", "shift()", "unshift()"]', 'push()'),
(10, 'tf', 'Flexbox is used for 1-dimensional layouts.', '["True", "False"]', 'True'),
(10, 'mcq', 'Which protocol is secure version of HTTP?', '["HTTPS", "FTP", "SSH", "SMTP"]', 'HTTPS');

-- Seed Questions for Quiz 11 (DSA)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(11, 'mcq', 'Which data structure follows LIFO?', '["Stack", "Queue", "Array", "Linked List"]', 'Stack'),
(11, 'tf', 'Binary Search requires array to be sorted.', '["True", "False"]', 'True'),
(11, 'blank', 'Average time complexity of Quick Sort? (e.g. O(n log n))', NULL, 'O(n log n)'),
(11, 'mcq', 'Which data structure uses FIFO?', '["Queue", "Stack", "Tree", "Graph"]', 'Queue'),
(11, 'tf', 'A tree with no cycles is a Graph.', '["True", "False"]', 'True'),
(11, 'mcq', 'Worst-case time complexity of Linear Search?', '["O(n)", "O(1)", "O(log n)", "O(n^2)"]', 'O(n)'),
(11, 'blank', 'In BST, left child is always ___ than parent.', NULL, 'smaller'),
(11, 'mcq', 'Which algorithm finds shortest path in weighted graph?', '["Dijkstra Algorithm", "Kruskal Algorithm", "Prim Algorithm", "BFS"]', 'Dijkstra Algorithm'),
(11, 'tf', 'Hash tables offer O(1) average lookup time.', '["True", "False"]', 'True'),
(11, 'mcq', 'What is recursion?', '["A function calling itself", "Looping infinitely", "Memory allocation", "Sorting technique"]', 'A function calling itself');

-- Seed Questions for Quiz 12 (Computer Science Fundamentals)
INSERT INTO `questions` (`quiz_id`, `type`, `question_text`, `choices_json`, `correct_answer`) VALUES
(12, 'mcq', 'How many bits make 1 byte?', '["8", "4", "16", "32"]', '8'),
(12, 'tf', 'Hexadecimal system uses base 16.', '["True", "False"]', 'True'),
(12, 'blank', 'What does ASCII stand for? (First word)', NULL, 'American'),
(12, 'mcq', 'Which component is considered brain of computer?', '["CPU", "Hard Drive", "RAM", "GPU"]', 'CPU'),
(12, 'tf', 'Software refers to physical parts of a computer.', '["True", "False"]', 'False'),
(12, 'mcq', 'Which logic gate outputs TRUE only when both inputs are TRUE?', '["AND", "OR", "NOT", "XOR"]', 'AND'),
(12, 'blank', '1 Kilobyte (KB) equals ___ bytes.', NULL, '1024'),
(12, 'mcq', 'Who is known as Father of Modern Computer Science?', '["Alan Turing", "Charles Babbage", "Bill Gates", "Steve Jobs"]', 'Alan Turing'),
(12, 'tf', 'Linux is an open-source operating system.', '["True", "False"]', 'True'),
(12, 'mcq', 'Which device displays graphical output to users?', '["Monitor", "Keyboard", "Mouse", "Scanner"]', 'Monitor');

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

SET FOREIGN_KEY_CHECKS = 1;

