# 1378 Replace Employee ID With The Unique Identifier
## Problem
Write a solution to show the unique ID of each user, If a user does not have a unique ID replace just show null.

**Link:** https://leetcode.com/problems/replace-employee-id-with-the-unique-identifier/

## Solution

~~~sql
SELECT u.unique_id, e.name
FROM Employees e
LEFT JOIN EmployeeUNI u
ON e.id = u.id;
~~~

**Pattern:** LEFT JOIN

**Time Complexity:** O(n + m), where n is the number of employees and m is the number of unique identifiers

## Explanation

To get the resulted table I performed left join on the employees table as we needed the list of all the employee name and their unique IDs and if they are absent null had to be shown.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 925 ms | 97.35% |