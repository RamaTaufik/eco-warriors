CREATE DATABASE db_eco_war;
USE db_eco_war;

CREATE TABLE `t_achievements` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(255) NOT NULL,
  `score_fire` INT NULL,
  `score_destroyer` INT NULL,
  `score_time` INT NULL,
  `score_achievement` INT NULL,
  PRIMARY KEY(id)
);