# 0175 Combine Two Tables
## Problem
Write a solution to report the first name, last name, city, and state of each person in the Person table. If the address of a personId is not present in the Address table, report null instead.

**Link:** https://leetcode.com/problems/combine-two-tables/

## Solution

~~~sql
SELECT p.firstName, p.lastName, a.city, a.state
FROM Person p
LEFT JOIN Address a
ON p.personId = a.personId;
~~~

**Pattern:** Left Join

**Time Complexity:** O(n + m), where n is the number of rows in Person table and m is the number of rows in Address table

## Explanation
To get all the data from the Person Table I applied LEFT JOIN to the Address. So if the data for the person is not present in the Address Table it will show up as null.
## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 403 ms | 58.04% |