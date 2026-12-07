# Write your MySQL query statement below
select Employee.name,bonus.bonus from employee left join bonus on bonus.empid=employee.empid where bonus.bonus<1000 or bonus.bonus is null;