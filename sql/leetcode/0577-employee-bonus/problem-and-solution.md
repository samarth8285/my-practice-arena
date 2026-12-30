# 0577 Employee Bonus
## Problem
Write a solution to report the name and bonus amount of each employee who satisfies either of the following:
- The employee has a bonus less than 1000.
- The employee did not get any bonus.

**Link:** https://leetcode.com/problems/employee-bonus/

## Solution

~~~sql
SELECT e.name, b.bonus
FROM Employee e
LEFT JOIN Bonus b
ON e.empId = b.empId
WHERE b.bonus < 1000 OR b.bonus IS NULL;
~~~

**Pattern:** Self Left Join and Null filtering

**Time Complexity:** O(n)

## Explanation
I self joined the tables using the left join to get the list of all the employees who are getting bonus and those who are not. Then i filtered the rows which met the conditions.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 862 ms | 68.64% |