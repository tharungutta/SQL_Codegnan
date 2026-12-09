USE cdg_jfs_hyd_059;
create table employee(
emp_id int,
emp_name varchar(50),
salary int,
department varchar(50));

INSERT INTO employee (emp_id, emp_name, salary, department) VALUES
(1, 'Ravi Kumar', 45000, 'IT'),
(2, 'Sneha Reddy', 52000, 'HR'),
(3, 'Arjun Sharma', 60000, 'Finance'),
(4, 'Priya Nair', 48000, 'IT'),
(5, 'Kiran Rao', 55000, 'Marketing'),
(6, 'Anjali Singh', 62000, 'Finance'),
(7, 'Vikram Patel', 40000, 'Support'),
(8, 'Divya Menon', 58000, 'HR'),
(9, 'Suresh Babu', 70000, 'IT'),
(10, 'Meena Iyer', 47000, 'Marketing');

INSERT INTO employee (emp_id, emp_name, salary, department) VALUES
(11, 'Tharun Kumar', 45000, 'IT'),
(12, 'Tharun challa', 60000, 'ECE');

SELECT department , count(*)
FROM employee
GROUP BY department;

SELECT department , ROUND(AVG(salary),2)
fROM employee
WHERE salary > 50000
GROUP BY department;

SELECT department,MAX(salary)
FROM employee
GROUP BY department;

SELECT department , count(emp_id) AS EMPID
FROM employee
GROUP BY department
HAVING EMPID >2;

SELECT department , ROUND(AVG(salary),2) AS AVG_SAL
fROM employee
GROUP BY department
HAVING  AVG_SAL > 50000;

SELECT department
FROM employee
GROUP BY department
HAVING MAX(salary) > 30000;

SELECT department,SUM(salary) 
FROM employee
WHERE salary> 25000
GROUP BY department
HAVING SUM(salary) > 40000
ORDER BY SUM(salary) DESC;

SELECT emp_name , salary
fROM employee
ORDER BY salary;

SELECT emp_name , department , salary
FROM employee
ORDER BY department  , salary DESC;

SELECT emp_name,salary
FROM employee
ORDER BY salary DESC
LIMIT 4
OFFSET 1;

