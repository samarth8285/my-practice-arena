# 1873 Calculate Special Bonus
## Problem
Write a solution to calculate the bonus of each employee. The bonus of an employee is 100% of their salary if the ID of the employee is an odd number and the employee's name does not start with the character 'M'. The bonus of an employee is 0 otherwise.

Return the result table ordered by employee_id.

**Link:** https://leetcode.com/problems/calculate-special-bonus/

## Solution

~~~sql
SELECT employee_id,
    (
        CASE 
            WHEN employee_id % 2 = 1 AND name NOT LIKE 'M%' THEN salary
            ELSE 0 
        END
    ) AS bonus
FROM Employees
ORDER BY employee_id ASC;
~~~

**Pattern:** Conditional selection using CASE statement

**Time Complexity:** O(n log n) due to ORDER BY clause

## Explanation

To assign values based on specific conditions to a column I used CASE WHEN statement, and then alias to give the column name as per the question.

Since it also asked to sort it by *employee_id* column in ascending order I used ORDER BY clause and ASC keyword.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 495 ms | 95.04% |