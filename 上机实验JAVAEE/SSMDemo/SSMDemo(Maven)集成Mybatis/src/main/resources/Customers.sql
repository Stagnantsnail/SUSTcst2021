USE `test`;

CREATE TABLE  `customer` (
    `id` INT PRIMARY KEY AUTO_INCREMENT,
    `custname` VARCHAR(20),
    `pwd` VARCHAR(30),
    `age` INT,
    `address` VARCHAR(30)
);

INSERT INTO `test`.customer (custname, pwd, age, address)
        VALUES( '王芳','w007',23,'人民中路782号' );
INSERT INTO `test`.customer (custname, pwd, age, address)
        VALUES( '孙娟','s137',22,'中山路172号' );

insert into customer(custname, pwd, age, address) values();