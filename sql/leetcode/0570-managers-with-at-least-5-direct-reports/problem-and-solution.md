# 0570 Managers with at Least 5 Direct Reports
## Problem
Write a solution to find managers with at least five direct reports.

**Link:** https://leetcode.com/problems/managers-with-at-least-5-direct-reports/

## Solution

~~~sql
WITH manager_with_reporties AS (
    SELECT managerId, COUNT(managerId) AS count_of_reporties
    FROM Employee
    GROUP BY managerId
)

SELECT e.name
FROM Employee e
JOIN manager_with_reporties m
ON e.id = m.managerId
WHERE m.count_of_reporties >= 5;
~~~

**Pattern:** CTE, Group By, Join

**Time Complexity:** O(n)

## Explanation
I first counted for each manager ID how many reporties are there and stored it in the table. Then I joined it with the Employee table to get the names of those managers have more than 5 reporties.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 314 ms | 68.01% |