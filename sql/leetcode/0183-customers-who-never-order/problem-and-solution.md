# 0183 Customers Who Never Order
## Problem
Write a solution to find all customers who never order anything.

**Link:** https://leetcode.com/problems/customers-who-never-order/

## Solution

~~~sql
SELECT name AS Customers
FROM Customers
WHERE id NOT IN (
    SELECT DISTINCT customerId
    FROM Orders
);
~~~

**Pattern:** Sub Query

**Time Complexity:** O(n)

## Explanation

To solve the problem I used a sub-query to get the list of distinct customer ids and then used the output to filter out those id which are absent in the output. Thus getting the list of the customers which do not order.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 466 ms | 85.31% |