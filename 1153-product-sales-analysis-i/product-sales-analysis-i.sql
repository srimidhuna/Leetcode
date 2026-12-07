# Write your MySQL query statement below
select Product.product_name, Sales.year,sales.price
from sales join product where product.product_id=sales.product_id;