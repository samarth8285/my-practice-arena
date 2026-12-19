# 0028 Find the Index of the First Occurrence in a String
## Problem
Given two strings needle and haystack, return the index of the first occurrence of needle in haystack, or -1 if needle is not part of haystack.

**Link:** https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/

## Solution

~~~py
def strStr(haystack: str, needle: str) -> int:
    if len(needle) > len(haystack):
        return -1
    
    found_from_index = -1
    i, j = 0, 0

    while (i < len(haystack)) and (j < len(needle)):
        if haystack[i] != needle[j]:
            i = found_from_index if found_from_index != -1 else i
            found_from_index = -1
            j = 0
        else:
            found_from_index = i if found_from_index == -1 else found_from_index
            j += 1
        i += 1
    
    if j == len(needle):
        return found_from_index

    return -1
~~~

**Pattern:** Brute force string matching (two pointers with backtracking)

**Time Complexity:** O(n x m), where n = len(haystack), m = len(needle)

**Space Complexity:** O(1)

## Explanation

To solve this problem I started by comparing each character of haystack string and needle string. If the first character matched I stored its value, and proceed ahead. If there was a mismatch at the start or in the middle I reset the pointer to either next element from the point of match or next element in continuance. I also made sure to reset the pointer to start of the needle string so that it can be properly compared.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 3 ms | 8.13% |
| Memory Used | 19.24 MB | 25.02% |