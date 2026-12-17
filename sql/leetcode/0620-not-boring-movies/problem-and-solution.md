# 0620 Not Boring Movies

## Problem
Write a solution to report the movies with an odd-numbered ID and a description that is not "boring".

Return the result table ordered by rating in descending order.


**Link:** https://leetcode.com/problems/not-boring-movies/

## Solution

~~~sql
SELECT *
FROM Cinema
WHERE id % 2 = 1 AND description <> "boring"
ORDER BY rating DESC;
~~~

**Pattern:** Modulo operation and filtering and sorting

**Time Complexity:** O(n log n) due to ORDER BY

## Explanation

To solve this problem I filtered out those rows which has odd *id* values and description not having "boring" in them.

Once we got the required rows I sorted them using ORDER BY clause and DESC keyword for descending nature.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 203ms | 99.90% |