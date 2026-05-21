CREATE DATABASE IF NOT EXISTS gesuser
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;


CREATE USER IF NOT EXISTS 'gesuser_user'@'localhost'
    IDENTIFIED BY 'gesuser2025';

GRANT ALL PRIVILEGES ON gesuser.* TO 'gesuser_user'@'localhost';
FLUSH PRIVILEGES;


USE gesuser;

CREATE TABLE IF NOT EXISTS users (
    id       INT          NOT NULL AUTO_INCREMENT,
    name     VARCHAR(100) NOT NULL,
    email    VARCHAR(150) NOT NULL,
    password VARCHAR(255) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE  KEY uk_email (email)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_unicode_ci;


INSERT IGNORE INTO users (name, email, password) VALUES
    ('die',    'die@gmail.com',    'comprendtout'),
    ('Mariam', 'mariam@gmail.com', 'passer2'),
    ('Omar',   'omar@gmail.com',   'passer3');

SELECT CONCAT('Setup complete. Users in table: ', COUNT(*)) AS result
FROM users;

