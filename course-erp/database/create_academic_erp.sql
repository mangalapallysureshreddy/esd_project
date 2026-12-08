-- Run order: 1) create  2) alter  3) insert
DROP DATABASE IF EXISTS academic_erp;
CREATE DATABASE academic_erp CHARACTER SET utf8mb4;
USE academic_erp;

CREATE TABLE departments (
    department_id  BIGINT      NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name           VARCHAR(50) NOT NULL,
    capacity       INT         NOT NULL
);

CREATE TABLE employees (
    employee_id      BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    first_name       VARCHAR(50)  NOT NULL,
    last_name        VARCHAR(50),
    email            VARCHAR(150) NOT NULL,
    title            VARCHAR(50),
    photograph_path  VARCHAR(255),
    department       BIGINT       NOT NULL
);

CREATE TABLE courses (
    course_id    BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    course_code  VARCHAR(12)  NOT NULL,
    name         VARCHAR(100) NOT NULL,
    description  VARCHAR(500),
    year         INT,
    term         VARCHAR(20),
    faculty      VARCHAR(100),
    credits      INT          NOT NULL,
    capacity     INT          NOT NULL
);

CREATE TABLE specialisation (
    specialisation_id  BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    code               VARCHAR(10)  NOT NULL,
    name               VARCHAR(100) NOT NULL,
    description        VARCHAR(500),
    year               INT,
    credits_required   INT
);

CREATE TABLE specialisation_course (
    id                 BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    specialisation_id  BIGINT NOT NULL,
    course_id          BIGINT NOT NULL
);

CREATE TABLE course_prerequisite (
    id            BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    course_id     BIGINT NOT NULL,
    prerequisite  BIGINT NOT NULL,
    description   VARCHAR(255)
);

CREATE TABLE course_schedule (
    id         BIGINT      NOT NULL AUTO_INCREMENT PRIMARY KEY,
    course_id  BIGINT      NOT NULL,
    time       VARCHAR(11) NOT NULL,
    day        VARCHAR(10) NOT NULL,
    room       VARCHAR(20) NOT NULL,
    building   VARCHAR(50) NOT NULL
);
