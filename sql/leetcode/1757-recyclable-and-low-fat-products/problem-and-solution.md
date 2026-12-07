# 1757 Recyclable and Low Fat Products

## Problem
A Products table has product_id, low_fats and recyclable. Both flag columns hold 'Y' or 'N'. Return the ids of products that are both low fat and recyclable.

**Link:** https://leetcode.com/problems/recyclable-and-low-fat-products/

## Solution
~~~sql
SELECT product_id
FROM  Products
WHERE low_fats = 'Y' AND recyclable = 'Y';
~~~

**Pattern:** Filtering with WHERE

**Time Complexity:** O(n) full scan

## Explanation
The requirements were to select unique product IDs from the Products table, since *product_id* was already a primary key there were no duplicates in it.

After that the conditon was to display the product id which were both low fat and recyclable, thus the *AND* condition came into play and it helped selecting only those rows which were satisfied both the conditions.


## Result

|Parameter | Value |
| :- | :- |
| Runtime | 629ms |
