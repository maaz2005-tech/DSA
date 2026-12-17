# Write your MySQL query statement below
SELECT ROUND(
    COUNT(*)*100/(SELECT COUNT(DISTINCT customer_id) FROM Delivery)
    , 2
)
AS immediate_percentage
FROM Delivery d WHERE  customer_pref_delivery_date=(SELECT MIN(order_date) FROM Delivery WHERE d.customer_id=customer_id)
