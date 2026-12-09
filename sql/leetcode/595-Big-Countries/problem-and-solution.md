# 595 Big Countries

## Problem
Write a solution to find the name, population, and area of the big countries.

**Link:** https://leetcode.com/problems/big-countries/

## Solution
~~~sql
SELECT name, population, area
FROM World
WHERE area >= 3000000 OR population >= 25000000;
~~~

**Pattern:** Filtering using WHERE and Conditions

**Time Complexity:** O(n), full table scan

## Explanation

To solve this problem we had to filter out those rows which satisfied either of the following conditions:
    
    1. area is atleast 3000000
    2. population is atleast 25000000

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 404ms | 13.79% |