# Write your MySQL query statement below
SELECT f.reports_to AS employee_id, s.name , COUNT(*) as reports_count, ROUND(SUM(f.age)/COUNT(*)) AS average_age 
FROM Employees f JOIN Employees s ON f.reports_to=s.employee_id
GROUP BY s.employee_id ORDER BY employee_id