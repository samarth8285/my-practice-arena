# 0584 Find Customer Referee

## Problem
A Customer table has id, name and referee_id. Return the names of customers who were not referred by the customer with id 2. You can return them in any order.

**Link:** https://leetcode.com/problems/find-customer-referee/

## Solution

~~~sql
SELECT name
FROM Customer
WHERE referee_id != 2 OR referee_id IS NULL;
~~~

**Pattern:** Filtering with WHERE and handling NULL

**Time Complexity:** O(n) full table scan

## Explanation

In this problem I had to find the names of the customers which were not refered with ID 2 or not refered by anyone.

To address this problem I used WHERE clause and used OR condition so that if either one gets validated we can have the customer name.

## Result

|Parameter | Value | Beats
| :- | :- | :- |
| Runtime | 478ms | 73.33% |