DROP TABLE IF EXISTS `authorities`;
DROP TABLE IF EXISTS `users`;

CREATE TABLE `users`(
    `username` VARCHAR(50) NOT NULL,
    `password` VARCHAR(68) NOT NULL,
    `enabled` tinyint NOT NULL,
    PRIMARY KEY (`username`)
)ENGINE=InnoDB DEFAULT CHARSET=latin1;

INSERT INTO `users` VALUES
('john', '{bcrypt}$2a$10$qG476UZjjHLeJRXSNJvApObEgnvUC5Ittsfjs/cQuKyN0howUqGBK', 1),
('mary', '{bcrypt}$2a$10$qG476UZjjHLeJRXSNJvApObEgnvUC5Ittsfjs/cQuKyN0howUqGBK', 1),
('susan', '{bcrypt}$2a$10$qG476UZjjHLeJRXSNJvApObEgnvUC5Ittsfjs/cQuKyN0howUqGBK', 1);

CREATE TABLE `authorities` (
    `username` varchar(50) not null,
    `authority` varchar(50) not null,
    unique key `authorities_idx_1` (`username`, `authority`),
    CONSTRAINT `authorities_ibfk_1` FOREIGN KEY (`username`) REFERENCES `users`(`username`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

INSERT INTO authorities
VALUES ('john', 'ROLE_EMPLOYEE'),
    ('mary', 'ROLE_MANAGER'),
    ('mary', 'ROLE_EMPLOYEE'),
    ('susan', 'ROLE_EMPLOYEE'),
    ('susan', 'ROLE_MANAGER'),
    ('susan', 'ROLE_ADMIN');