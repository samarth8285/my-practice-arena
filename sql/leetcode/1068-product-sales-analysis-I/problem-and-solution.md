# 1068 Product Sales Analysis I
## Problem
Write a solution to report the product_name, year, and price for each sale_id in the Sales table.

**Link:** https://leetcode.com/problems/product-sales-analysis-i/

## Solution

~~~sql
SELECT p.product_name, s.year, s.price
FROM Sales s
JOIN Product p
ON s.product_id = p.product_id;
~~~

**Pattern:** INNER JOIN

**Time Complexity:** O(n + m)

## Explanation
To get the required details I used INNER JOIN which can be acieved by simply using the JOIN keyword, and selecting the required columns.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1080 ms | 89.76% |