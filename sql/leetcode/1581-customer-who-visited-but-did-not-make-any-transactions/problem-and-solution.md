# 1581 Customer Who Visited but Did Not Make Any Transactions
## Problem
Write a solution to find the IDs of the users who visited without making any transactions and the number of times they made these types of visits.

Return the result table sorted in any order.

**Link:** https://leetcode.com/problems/customer-who-visited-but-did-not-make-any-transactions/

## Solution

~~~sql
SELECT v.customer_id, COUNT(v.customer_id) AS count_no_trans
FROM Visits v
LEFT JOIN Transactions t
ON v.visit_id = t.visit_id
WHERE t.amount IS NULL
GROUP BY v.customer_id;
~~~

**Pattern:** LEFT JOIN with NULL Check and GROUP BY

**Time Complexity:** O(n+m) where n is the number of visits and m is the number of transactions

## Explanation
To get the desired result I first joined the two tables on visit_id, and then filtered out those rows which has NULL as the transaction amount. Once I got the rows of data which did not make any transactions, I grouped the customer ID to get the number of times they did not perform any transaction.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1121 ms | 89.31% |