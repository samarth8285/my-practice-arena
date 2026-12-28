# 0197 Rising Temperature
## Problem
Write a solution to find all dates' id with higher temperatures compared to its previous calendar dates (yesterday).

**Link:** https://leetcode.com/problems/rising-temperature/

## Solution

~~~sql
SELECT w2.id AS Id
FROM Weather w1
JOIN Weather w2
ON w1.recordDate = DATE_SUB(w2.recordDate, INTERVAL 1 DAY)
WHERE w1.temperature < w2.temperature;
~~~

**Pattern:** SELF JOIN and DATE Manipulation

**Time Complexity:** O(n)

## Explanation
I joined the two table on the date condition where I subtracted one of the table's date by 1 DAY. Then chose those ids which had higher temperature the next day.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 341 ms | 93.26% |