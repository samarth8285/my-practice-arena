-- Pattern: LEFT JOIN with NULL Check and GROUP BY
-- Time: O(n+m) where n is the number of visits and m is the number of transactions

SELECT v.customer_id, COUNT(v.customer_id) AS count_no_trans
FROM Visits v
LEFT JOIN Transactions t
ON v.visit_id = t.visit_id
WHERE t.amount IS NULL
GROUP BY v.customer_id;