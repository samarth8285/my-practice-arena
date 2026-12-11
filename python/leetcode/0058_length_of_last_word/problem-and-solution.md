# 58 Length of Last Word

## Problem
Given a string s consisting of words and spaces, return the length of the last word in the string.

A word is a maximal substring consisting of non-space characters only.

**Link:** https://leetcode.com/problems/length-of-last-word/

## Solution

~~~py
def lengthOfLastWord(s: str) -> int:
    s = s.strip()
    list_of_words = s.split(" ")
    return len(list_of_words[-1])
~~~

**Pattern:** String manipulation

**Time Complexity:** O(n)

**Space Complexity:** O(n), n is the number of words

## Explanation

To solve this problem I first removed the extra spaces from the string using *strip()*. Then split the string using space as a point of splitting.

To get the length of the last word I used negative index of python and *len()*.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
|Runtime | 0ms | 100.00% |
| Memory Used| 19.12MB | 56.39% | 