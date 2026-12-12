# 344 Reverse String

## Problem
Write a function that reverses a string. The input string is given as an array of characters s.
You must do this by modifying the input array in-place with O(1) extra memory.

**Link:** https://leetcode.com/problems/reverse-string/

## Solution

~~~py
def reverseString(s: list[str]) -> None:
    s_length = len(s)

    i, j = 0, s_length-1

    while i < j:
        temp = s[i]
        s[i] = s[j]
        s[j] = temp

        i += 1
        j -= 1
~~~

**Pattern:** Two Pointer

**Time Complexity:** O(n)

**Space Complexity:** O(1)

## Explanation

To solve this problem I used the two pointer approach.
1st pointer starting at index 0 and 2nd pointer starting index n-1, where n is length of list.

Swapping values 1st and 2nd pointer we can reverse the list in place. And it will stop once these pointers cross each other.

Since we are modifying the list in place there is no need to return anything and takes only O(1) space.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 0ms | 100.00% |
| Memory Used | 23.58MB | 20.55% |