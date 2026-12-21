# Write your MySQL query statement below
SELECT DISTINCT employee_id FROM Employees
WHERE manager_id!="null"  AND manager_id NOT IN(SELECT DISTINCT employee_id FROM Employees) AND salary<30000
ORDER BY employee_id