# 0125 Valid Palindrome

## Problem
A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string s, return true if it is a palindrome, or false otherwise.

**Link:** https://leetcode.com/problems/valid-palindrome/

## Solution

~~~py
def isPalindrome(s: str) -> bool:
    i, j = 0, len(s)-1

    while i < j:
        if s[i].isalnum() and s[j].isalnum():
            char_1 = s[i].lower()
            char_2 = s[j].lower()

            if char_1 != char_2:
                return False
            i += 1
            j -= 1
        elif not s[i].isalnum():
            i += 1
        else:
            j -= 1

    return True
~~~

**Pattern:** String Manipulation, Two pointer

**Time Complexity:** O(n), where n is the length of the string

**Space Complexity:** O(1)

## Explanation
Using two pointer approach to traverse the string from the start and end at the same time, and I compared the characters only when they are either alphabet or number, if not skipping over them.

If the characters don't match I return false else true.
## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 11ms | 24.22% |
| Memory Used | 19.60MB | 65.70% |