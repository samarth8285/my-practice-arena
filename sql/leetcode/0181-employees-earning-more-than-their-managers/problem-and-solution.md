# 0181 Employees Earning More Than Their Managers
## Problem
Write a solution to find the employees who earn more than their managers.

**Link:** https://leetcode.com/problems/employees-earning-more-than-their-managers/

## Solution

~~~sql
SELECT e.name AS Employee
FROM Employee e
JOIN Employee m
ON e.managerId = m.id
WHERE e.salary > m.salary;
~~~

**Pattern:** Self Join

**Time Complexity:** O(n)

## Explanation
To solve this problem, I self joined the tables on employee id and manager id. From the result I filtered out those rows who were earning more than their manager and displayed names.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 302 ms | 96.50% |