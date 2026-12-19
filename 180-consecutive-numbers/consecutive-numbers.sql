# Write your MySQL query statement below
SELECT DISTINCT a.num AS ConsecutiveNums 
FROM Logs a 
JOIN Logs b ON a.id=1+b.id AND a.num=b.num 
JOIN Logs c ON b.id=1+c.id AND b.num=c.num
GROUP BY a.num