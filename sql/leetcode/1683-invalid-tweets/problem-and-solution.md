# 1683 Invalid Tweets

## Problem
Write a solution to find the IDs of the invalid tweets. The tweet is invalid if the number of characters used in the content of the tweet is strictly greater than 15.

**Link:** https://leetcode.com/problems/invalid-tweets/

## Solution

~~~sql
SELECT tweet_id
FROM Tweets
WHERE CHAR_LENGTH(content) > 15;
~~~

**Pattern:** Filter rows based on condition 

**Time Complexity:** O(n)

## Explanation
To solve this problem I filtered the rows who had the length of the content more than 15. And to get the length of the content I used the CHAR_LENGTH() in MySQL.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 481ms | 98.16% |
