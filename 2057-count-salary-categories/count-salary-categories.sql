# Write your MySQL query statement below
WITH cte AS(
    SELECT (
        IF(
            income<20000,
            "Low Salary",
            IF(
                income<=50000,
                "Average Salary",
                "High Salary"
            )
        )
    ) AS category, account_id
    FROM Accounts
)
,
category_table AS (
    SELECT 'Low Salary' AS category
    UNION ALL
    SELECT 'Average Salary'
    UNION ALL
    SELECT 'High Salary'
)
SELECT c.category,COUNT(account_id) AS accounts_count
FROM category_table c
LEFT JOIN cte ON c.category = cte.category
GROUP BY c.category