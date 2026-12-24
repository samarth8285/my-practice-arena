# 0392 Is Subsequence
## Problem
Given two strings s and t, return true if s is a subsequence of t, or false otherwise.

**Link:** https://leetcode.com/problems/is-subsequence/

## Solution

~~~java
class Solution {
    public boolean isSubsequence(String s, String t) {
        int m = s.length(), n = t.length();

        if (m > n) {
            return false;
        }

        int i = 0, j = 0;

        while (i < n && j < m) {
            if (s.charAt(j) == t.charAt(i)){
                j += 1;
            }
            i += 1;
        }

        return (j == m);
    }
}
~~~

**Pattern:** String Traversal

**Time Complexity:** O(n), where n is the length of String t

**Space Complexity:** O(1)

## Explanation
Before traversal I compared the length of string s and t, if length of string s is higher then subsequence is not possible thus returning false.

I traversed both the string, and only moved to the second character of string s when a match is found else just moved to the next character of t. At the end I compared whether all the elements of the string s was traversed or not and based on that I returned the result.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1 ms | 96.75% |
| Memory Used | 42.10 MB | 86.85% |