CREATE DATABASE mybatis;

USE mybatis;

CREATE TABLE t_customer (
                            id int(32) PRIMARY KEY AUTO_INCREMENT,
                            username varchar(50),
                            jobs varchar(50),
                            phone varchar(16)
);

INSERT INTO t_customer VALUES ('101', 'joy', 'doctor', '13745874578');
INSERT INTO t_customer VALUES ('102', 'tom', 'doctor', '15345874578');
INSERT INTO t_customer VALUES ('103', 'davi', 'teacher', '189745874578');
INSERT INTO t_customer VALUES ('104', 'tonny', 'teacher', '13545874578');
INSERT INTO t_customer VALUES ('104', 'Jessy', 'worker', '13645874578');
