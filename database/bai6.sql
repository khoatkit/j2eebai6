-- Script SQL tham khao cho CSDL bai6_security (MySQL 8+)
-- Luu y: Khi chay ung dung Spring Boot, Hibernate (ddl-auto=update) va DataInitializer.java
-- se tu dong tao bang va chen 2 tai khoan demo (da bam BCrypt).
-- Ban chi can tao database rong hoac chay script nay neu muon xem cau truc bang truoc.

CREATE DATABASE IF NOT EXISTS bai6
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE bai6;

-- Bang role (bat buoc dung prefix ROLE_ cho hasRole trong Spring Security)
CREATE TABLE IF NOT EXISTS role (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

-- Bang account (cot password luu chuoi bam BCrypt, khong luu plaintext)
CREATE TABLE IF NOT EXISTS account (
    id INT AUTO_INCREMENT PRIMARY KEY,
    login_name VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

-- Bang trung gian nhieu-nhieu
CREATE TABLE IF NOT EXISTS account_role (
    account_id INT NOT NULL,
    role_id INT NOT NULL,
    PRIMARY KEY (account_id, role_id),
    CONSTRAINT fk_account FOREIGN KEY (account_id) REFERENCES account(id) ON DELETE CASCADE,
    CONSTRAINT fk_role FOREIGN KEY (role_id) REFERENCES role(id) ON DELETE CASCADE
);
