CREATE DATABASE bank;
USE bank;

CREATE TABLE accounts(
    acc_no BIGINT PRIMARY KEY,
    cus_name VARCHAR(50),
    balance DOUBLE DEFAULT 0.00
);

CREATE TABLE transactions(
    tid INT AUTO_INCREMENT PRIMARY KEY,
    acc_no BIGINT,
    type VARCHAR(20),
    amount DOUBLE,
    tdate TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

delimiter $$
CREATE PROCEDURE crtacc(in acc_no bigint,in cus_name varchar(50),in amount Double)
begin
insert into accounts values(acc_no,cus_name,amount);
end $$
delimiter ;

delimiter $$
CREATE PROCEDURE show_bal(in accno bigint (10),out amt double )
begin
select balance  from accounts where acc_no=accno into amt;
end $$
delimiter ;