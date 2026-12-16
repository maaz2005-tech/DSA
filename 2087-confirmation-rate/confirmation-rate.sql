# Write your MySQL query statement below
SELECT s.user_id,
CASE
    WHEN s.user_id=c.user_id IS NULL THEN 0
    ELSE ROUND((SELECT COUNT(*) FROM Confirmations 
    WHERE action='confirmed' AND user_id=s.user_id
    )/COUNT(c.action),2)
END
AS confirmation_rate
FROM Signups s 
LEFT JOIN Confirmations c 
ON s.user_id=c.user_id
GROUP BY s.user_id
