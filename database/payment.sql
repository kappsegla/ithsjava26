use sakila;
CREATE TABLE spending
(
    customer_id smallint unsigned,
    summary     decimal(5, 2),
    FOREIGN KEY (customer_id) REFERENCES customer (customer_id)
);
start transaction;
SELECT SUM(amount)
FROM payment
WHERE customer_id = 1;
SELECT SUM(amount)
FROM payment
WHERE customer_id = 1;
SELECT SUM(amount)
FROM payment
WHERE customer_id = 1
into @A;
INSERT INTO spending (customer_id, summary)
VALUES (1, @A);
commit;

start transaction;
update spending
set summary = 29
where customer_id = 1;
start transaction;

CALL film_in_stock(1, 1, @count);
select @count;
CREATE USER 'dev'@'%' IDENTIFIED BY 'pass123';
grant select (actor_id) on sakila.actor to 'dev'@'%';

select *
from actor;
delete
from actor
where actor_id = 1;
