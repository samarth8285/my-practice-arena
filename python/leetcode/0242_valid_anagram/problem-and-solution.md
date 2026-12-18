# 0242 Valid Anagram
## Problem
Given two strings s and t, return true if t is an anagram of s, and false otherwise.

**Link:** https://leetcode.com/problems/valid-anagram/

## Solution

~~~py
def isAnagram(s: str, t: str) -> bool:
    if len(s) != len(t):
        return False
    
    char_dict_of_s = {}

    for char in s:
        if char in char_dict_of_s:
            char_dict_of_s[char] += 1
        else:
            char_dict_of_s[char] = 1
    
    for char in t:
        if char in char_dict_of_s and char_dict_of_s[char] > 0:
            char_dict_of_s[char] -= 1
        else:
            return False
    
    return True
~~~

**Pattern:** Hash Table

**Time Complexity:** O(n)

**Space Complexity:** O(n) where n is the length of the unique characters in the string

## Explanation

By first comparing the length of both the strings we can say if they don't match they are not anagram of each other.

If they match then we just count the number of characters and compare them if found not same or different character present then as well they are not anagram of each other.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 14 ms | 38.82% |
| Memory Used | 19.44 MB | 45.32% |
