# Write your MySQL query statement below
select EmployeeUni.unique_id, Employees.name from employees left join employeeuni on employees.id=employeeuni.id;