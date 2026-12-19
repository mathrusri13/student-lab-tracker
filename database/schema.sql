CREATE DATABASE IF NOT EXISTS lab_tracker_db;
USE lab_tracker_db;

CREATE TABLE IF NOT EXISTS project_tasks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    module_name VARCHAR(100) NOT NULL,
    status VARCHAR(20) NOT NULL,
    due_date DATE NOT NULL,
    remarks VARCHAR(255)
);

-- Optional sample data
INSERT INTO project_tasks (student_name, module_name, status, due_date, remarks) VALUES
('Ananya', 'Database Schema & Entity', 'DONE', CURDATE(), 'MySQL table tested'),
('Rahul', 'Spring Boot REST API', 'IN_PROGRESS', DATE_ADD(CURDATE(), INTERVAL 1 DAY), 'Working on validation'),
('Sneha', 'Frontend UI & Integration', 'PENDING', DATE_ADD(CURDATE(), INTERVAL 2 DAY), 'Fetch API pending');
