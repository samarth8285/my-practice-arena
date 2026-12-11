# 1148 Article Views

## Problem
Write a solution to find all the authors that viewed at least one of their own articles.

Return the result table sorted by id in ascending order.

**Link:** https://leetcode.com/problems/article-views-i/

## Solution

~~~sql
SELECT author_id AS id
FROM Views
WHERE author_id = viewer_id
GROUP BY author_id
ORDER BY author_id ASC;
~~~

**Pattern:** Sorting and grouping

**Time Complexity:** O(n)

## Explanation

To solve this problem I first filtered out the rows who have read their own articles, which addressed the first condition of author reading their own article atleast once.

To get distinct count I grouped the author_id column and ordered them in ascending order by using ORDER BY and ASC keywords.


## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 392ms | 80.57% |