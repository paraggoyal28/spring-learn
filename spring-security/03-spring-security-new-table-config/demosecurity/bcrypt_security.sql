DROP TABLE IF EXISTS `members`;
DROP TABLE IF EXISTS `roles`;

CREATE TABLE `members`(
    `user_id` VARCHAR(50) NOT NULL,
    `pw` VARCHAR(50) NOT NULL,
    `active` tinyint NOT NULL,
    PRIMARY KEY (`user_id`)
)ENGINE=InnoDB DEFAULT CHARSET=latin1;

ALTER TABLE `members`
MODIFY pw VARCHAR(68) NOT NULL;

INSERT INTO `members` VALUES
('john', '{bcrypt}$2a$10$qG476UZjjHLeJRXSNJvApObEgnvUC5Ittsfjs/cQuKyN0howUqGBK', 1),
('mary', '{bcrypt}$2a$10$qG476UZjjHLeJRXSNJvApObEgnvUC5Ittsfjs/cQuKyN0howUqGBK', 1),
('susan', '{bcrypt}$2a$10$qG476UZjjHLeJRXSNJvApObEgnvUC5Ittsfjs/cQuKyN0howUqGBK', 1);

select * from members;

CREATE TABLE `roles` (
    `user_id` varchar(50) not null,
    `role` varchar(50) not null,
    unique key `authorities_idx_1` (`user_id`, `role`),
    CONSTRAINT `authorities_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `members`(`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;


INSERT INTO roles
VALUES ('john', 'ROLE_EMPLOYEE'),
    ('mary', 'ROLE_MANAGER'),
    ('mary', 'ROLE_EMPLOYEE'),
    ('susan', 'ROLE_EMPLOYEE'),
    ('susan', 'ROLE_MANAGER'),
    ('susan', 'ROLE_ADMIN');