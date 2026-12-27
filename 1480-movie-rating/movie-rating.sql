# Write your MySQL query statement below

WITH cte AS (
    SELECT COUNT(DISTINCT movie_id) AS n,user_id
    FROM MovieRating
    GROUP BY user_id
),

cte2 AS (
    SELECT AVG(rating) as ar ,movie_id 
    FROM MovieRating 
    WHERE MONTH(created_at)=2
    AND YEAR(created_at)=2020
    GROUP BY movie_id
)

SELECT MIN(u.name) AS results
FROM Users u JOIN cte ON u.user_id=cte.user_id
WHERE cte.n=(SELECT MAX(n) FROM cte)

UNION ALL

SELECT MIN(m.title) AS results 
FROM Movies m JOIN cte2 ON m.movie_id = cte2.movie_id
WHERE cte2.ar=(SELECT MAX(ar) FROM cte2)
