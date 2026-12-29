# 0009 Palindrome Number

## Problem

Given an integer x, return True if it reads the same forwards and backwards.

**Link:** https://leetcode.com/problems/palindrome-number/

## Solution
~~~py
def isPalindrome(x: int) -> bool:   
    if x < 0:
        return False
    
    elif x < 10:
        return True
    
    str_x = str(x)
    length_of_x = len(str_x)

    i, j = 0, length_of_x-1

    while i < j:
        if str_x[i] != str_x[j]:
            return False
        i += 1
        j -= 1
    
    return True
~~~

**Pattern:** Two Pointer

**Time Complexity:** O(n), where n is number of digits

**Space Complexity:** O(n)

## Explanation

In this problem I had to find whether the number is palindrome or not, which means when read from front and back it should mean the same.

Since negative number can never be palindrome because of its sign, thus the result will always be false.

Single digit numbers would always be palindrome in nature, thus the result will be always be true.

Now all that remains are those which are 10 and above. For those number I converted them into strings and traversed them from both the sides, if any digit mismatches I return the result as false. If no such case is found then I return it true as it would be a palindrome.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 13ms | 62.03%
| Memory Used | 19.10MB | 82.69% |