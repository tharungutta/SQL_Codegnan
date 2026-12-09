CREATE DATABASE Sales_Practice;

USE Sales_Practice;

CREATE TABLE Sales (
    sale_id INT PRIMARY KEY,
    order_date DATE,
    customer_id INT,
    customer_name VARCHAR(50),
    region VARCHAR(30),
    category VARCHAR(30),
    product VARCHAR(50),
    quantity INT,
    unit_price DECIMAL(10,2),
    discount_pct DECIMAL(5,2),
    sales_amount DECIMAL(10,2),
    payment_mode VARCHAR(20),
    order_status VARCHAR(20)
);

INSERT INTO Sales VALUES
(1, '2026-01-05', 101, 'Arun', 'South', 'Electronics', 'Laptop', 2, 55000, 10, 99000, 'UPI', 'Delivered'),
(2, '2026-01-07', 102, 'Priya', 'North', 'Clothing', 'Shirt', 5, 1200, 5, 5700, 'Card', 'Delivered'),
(3, '2026-01-10', 103, 'Kiran', 'South', 'Electronics', 'Mobile', 3, 20000, 10, 54000, 'UPI', 'Delivered'),
(4, '2026-01-12', 104, 'Sneha', 'West', 'Furniture', 'Chair', 4, 3000, 5, 11400, 'Cash', 'Pending'),
(5, '2026-01-15', 105, 'Rahul', 'East', 'Clothing', 'Jeans', 3, 1800, 10, 4860, 'Card', 'Delivered'),
(6, '2026-01-18', 101, 'Arun', 'South', 'Electronics', 'Headphones', 4, 2500, 5, 9500, 'UPI', 'Delivered'),
(7, '2026-01-20', 106, 'Divya', 'West', 'Electronics', 'Laptop', 1, 60000, 5, 57000, 'Card', 'Delivered'),
(8, '2026-01-22', 107, 'Manoj', 'North', 'Furniture', 'Table', 2, 8000, 10, 14400, 'Cash', 'Cancelled'),
(9, '2026-02-02', 102, 'Priya', 'North', 'Clothing', 'Jeans', 4, 1800, 5, 6840, 'UPI', 'Delivered'),
(10, '2026-02-05', 108, 'Anu', 'South', 'Furniture', 'Chair', 3, 3000, 10, 8100, 'Card', 'Delivered'),
(11, '2026-02-08', 103, 'Kiran', 'South', 'Electronics', 'Laptop', 1, 55000, 5, 52250, 'UPI', 'Delivered'),
(12, '2026-02-11', 109, 'Vijay', 'East', 'Electronics', 'Mobile', 2, 20000, 10, 36000, 'Card', 'Pending'),
(13, '2026-02-14', 105, 'Rahul', 'East', 'Clothing', 'Shirt', 6, 1200, 5, 6840, 'Cash', 'Delivered'),
(14, '2026-02-17', 110, 'Meena', 'West', 'Furniture', 'Table', 3, 8000, 10, 21600, 'UPI', 'Delivered'),
(15, '2026-02-20', 106, 'Divya', 'West', 'Electronics', 'Headphones', 5, 2500, 10, 11250, 'Card', 'Delivered'),
(16, '2026-02-23', 111, 'Ravi', 'North', 'Electronics', 'Mobile', 2, 20000, 5, 38000, 'UPI', 'Delivered'),
(17, '2026-03-02', 101, 'Arun', 'South', 'Clothing', 'Shirt', 4, 1200, 10, 4320, 'Card', 'Delivered'),
(18, '2026-03-05', 108, 'Anu', 'South', 'Furniture', 'Table', 1, 8000, 5, 7600, 'UPI', 'Pending'),
(19, '2026-03-08', 112, 'Pooja', 'West', 'Clothing', 'Jeans', 5, 1800, 10, 8100, 'Cash', 'Delivered'),
(20, '2026-03-11', 109, 'Vijay', 'East', 'Electronics', 'Laptop', 2, 55000, 10, 99000, 'Card', 'Delivered'),
(21, '2026-03-14', 103, 'Kiran', 'South', 'Electronics', 'Mobile', 1, 20000, 5, 19000, 'UPI', 'Cancelled'),
(22, '2026-03-17', 110, 'Meena', 'West', 'Furniture', 'Chair', 5, 3000, 10, 13500, 'Card', 'Delivered'),
(23, '2026-03-20', 107, 'Manoj', 'North', 'Clothing', 'Shirt', 7, 1200, 5, 7980, 'UPI', 'Delivered'),
(24, '2026-03-23', 104, 'Sneha', 'West', 'Electronics', 'Mobile', 3, 20000, 10, 54000, 'Card', 'Pending'),
(25, '2026-03-25', 112, 'Pooja', 'West', 'Electronics', 'Headphones', 6, 2500, 5, 14250, 'UPI', 'Delivered'),
(26, '2026-03-28', 105, 'Rahul', 'East', 'Furniture', 'Chair', 2, 3000, 5, 5700, 'Cash', 'Delivered'),
(27, '2026-03-29', 102, 'Priya', 'North', 'Electronics', 'Mobile', 1, 20000, 10, 18000, 'UPI', 'Delivered'),
(28, '2026-03-30', 106, 'Divya', 'West', 'Clothing', 'Jeans', 3, 1800, 5, 5130, 'Card', 'Pending');

SELECT category,SUM(sales_amount)
FROM Sales
WHERE order_status = 'Delivered'
GROUP BY category;

SELECT region , sum(quantity)
FROM Sales
WHERE order_date BETWEEN '2026-02-01' AND '2026-02-28'
GROUP BY region;

SELECT category , SUM(sales_amount)
FROM Sales
GROUP BY category
 HAVING SUM(sales_amount) > 100000;

SELECT region , ROUND(AVG(sales_amount),2)
FROM Sales 
WHERE order_status = 'Delivered'
GROUP BY region
HAVING SUM(sales_amount) > 20000;

SELECT category , SUM(quantity)
FROM Sales
WHERE discount_pct > 5
GROUP BY category
HAVING SUM(quantity) > 5;

SELECT region, Sum(sales_amount) 
FROM Sales 
WHERE order_status = 'Delivered'



