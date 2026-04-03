-- ============================================================
-- Daily Menu Voting System - Database Initialization Script
-- ============================================================
-- This script creates the database schema and initializes with sample data
-- Database: MySQL 8.0+
-- ============================================================

-- Drop existing database if exists (CAUTION: This will delete all data)
DROP DATABASE IF EXISTS menu_voting_db;

-- Create new database
CREATE DATABASE menu_voting_db;
USE menu_voting_db;

-- ============================================================
-- TABLE 1: USERS
-- ============================================================
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    role ENUM('USER', 'ADMIN') NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- TABLE 2: DISHES
-- ============================================================
CREATE TABLE dishes (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    meal_type ENUM('BREAKFAST', 'LUNCH', 'DINNER') NOT NULL,
    menu_date DATE NOT NULL,
    vote_count INT DEFAULT 0,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_meal_date (menu_date, meal_type),
    INDEX idx_meal_type (meal_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- TABLE 3: VOTES
-- ============================================================
CREATE TABLE votes (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    dish_id BIGINT NOT NULL,
    vote_date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (dish_id) REFERENCES dishes(id) ON DELETE CASCADE ON UPDATE CASCADE,
    UNIQUE KEY unique_vote (user_id, dish_id, vote_date),
    INDEX idx_user_id (user_id),
    INDEX idx_dish_id (dish_id),
    INDEX idx_vote_date (vote_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- TABLE 4: VOTING_CONSTRAINTS
-- ============================================================
CREATE TABLE voting_constraints (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    meal_type ENUM('BREAKFAST', 'LUNCH', 'DINNER') NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    description VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_meal_type (meal_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- SAMPLE DATA - USERS (REMOVED - Users will register themselves)
-- ============================================================
-- Users register via the /register endpoint
-- No hardcoded credentials


-- ============================================================
-- SAMPLE DATA - DISHES (REMOVED - Admins will create dishes)
-- ============================================================
-- Dishes are created by administrators in the application

-- ============================================================
-- SAMPLE DATA - VOTING_CONSTRAINTS
-- ============================================================
INSERT INTO voting_constraints (meal_type, start_time, end_time, description) VALUES 
('BREAKFAST', '06:00:00', '09:30:00', 'Breakfast voting window'),
('LUNCH', '10:00:00', '12:30:00', 'Lunch voting window'),
('DINNER', '17:00:00', '19:00:00', 'Dinner voting window');

-- ============================================================
-- VERIFICATION QUERIES (Run these to verify setup)
-- ============================================================
-- SELECT 'Users Count:' as info, COUNT(*) as count FROM users
-- UNION ALL
-- SELECT 'Dishes Count:', COUNT(*) FROM dishes
-- UNION ALL
-- SELECT 'Voting Constraints Count:', COUNT(*) FROM voting_constraints;

-- Show all users
-- SELECT id, email, name, role FROM users;

-- Show all dishes for today
-- SELECT id, name, meal_type, menu_date FROM dishes WHERE menu_date = CURDATE() ORDER BY meal_type;
