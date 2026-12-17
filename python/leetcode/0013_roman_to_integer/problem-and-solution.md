# 0013 Roman to Integer

## Problem
Given a roman numeral, convert it to an integer.

**Link:** https://leetcode.com/problems/roman-to-integer/

## Solution

~~~py
def romanToInt(s: str) -> int:
    roman_numerals = {'I': 1, 'V': 5, 'X': 10, 'L': 50, 'C': 100, 'D': 500, 'M': 1000}
    result, i, n = 0, 0, len(s)

    while i < n :
        if i < n-1 and roman_numerals[s[i]] < roman_numerals[s[i+1]]:
            result += (roman_numerals[s[i+1]] - roman_numerals[s[i]])
            i += 2
        else:
            result += roman_numerals[s[i]]
            i += 1
    
    return result
~~~

**Pattern:** Hash Map

**Time Complexity:** O(n) where n is number of characters

**Space Complexity:** O(1)

## Explanation

To solve this problem I iterated over the roman numeral characters and added its integer value but when ever the next value was a greater than the current one, I subrcted the current value from the next value and added it's result to final value.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 13ms | 6.62% |
| Memory Used | 19.25MB | 25.18% |
