-- MySQL Schema for Employee Task Management System

-- Create database if not exists
CREATE DATABASE IF NOT EXISTS employee_task_db;
USE employee_task_db;

-- Employee table
CREATE TABLE IF NOT EXISTS employee (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    department VARCHAR(255),
    role VARCHAR(50) NOT NULL
);

-- Task table
CREATE TABLE IF NOT EXISTS task (
    task_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    priority ENUM('HIGH', 'MEDIUM', 'LOW') NOT NULL,
    deadline DATE,
    status ENUM('PENDING', 'IN_PROGRESS', 'COMPLETED') NOT NULL,
    employee_id BIGINT,
    FOREIGN KEY (employee_id) REFERENCES employee(id) ON DELETE SET NULL
);

-- Sample data
INSERT INTO employee (name, email, password, department, role) VALUES
('Admin User', 'admin@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'IT', 'ADMIN'),
('John Doe', 'john@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'HR', 'EMPLOYEE'),
('Jane Smith', 'jane@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Finance', 'EMPLOYEE');

INSERT INTO task (title, description, priority, deadline, status, employee_id) VALUES
('Complete Project Report', 'Prepare and submit the quarterly project report', 'HIGH', '2024-12-31', 'PENDING', 2),
('Update Employee Database', 'Clean up and update employee records', 'MEDIUM', '2024-12-15', 'IN_PROGRESS', 3),
('Review Budget', 'Review department budget for next quarter', 'LOW', '2025-01-15', 'COMPLETED', 2);