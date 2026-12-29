# Write your MySQL query statement below
WITH cte AS(
    SELECT DISTINCT visited_on as d FROM Customer
    WHERE DATE_SUB(visited_on,INTERVAL 6 DAY) >= (SELECT MIN(visited_on) FROM Customer)
)
,
cte2 AS(
    SELECT SUM(amount) AS amount , visited_on as d FROM Customer
    GROUP BY visited_on
)

SELECT cte.d as visited_on ,SUM(cte2.amount) as amount, ROUND(SUM(cte2.amount)/(COUNT(cte2.d)),2) AS average_amount
FROM cte2 CROSS JOIN cte 
WHERE cte2.d BETWEEN DATE_SUB(cte.d,INTERVAL 6 DAY) AND cte.d
GROUP BY cte.d


