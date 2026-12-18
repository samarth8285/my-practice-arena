# 0387 First Unique Character in a String
## Problem
Given a string s, find the first non-repeating character in it and return its index. If it does not exist, return -1.

**Link:** https://leetcode.com/problems/first-unique-character-in-a-string/

## Solution

~~~py
def firstUniqChar(s: str) -> int:
    char_map = {}

    for char in s:
        if char in char_map:
            char_map[char] = 0
        else:
            char_map[char] = 1
    
    for i in range(0, len(s)):
        if char_map[s[i]] == 1:
            return i
    
    return -1
~~~

**Pattern:** Hash Map

**Time Complexity:** O(n), where n is the number of length of string

**Space Complexity:** O(n), where n is number of unique characters in string

## Explanation

I created a character map which kept whether the character apperead once or more than once. If a character had more than once it is depected by 0 else 1. 

Then I re-iterated the string and returned index of the first character which only occurred once. If no such element existed then -1 is returned.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 42 ms | 93.95% |
| Memory Used | 19.61 MB | 21.52% |