# 0217 Contains Duplicate
## Problem
Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.

**Link:** https://leetcode.com/problems/contains-duplicate/

## Solution

~~~py
def containsDuplicate(nums: list[int]) -> bool:
    unique_nums = set()

    for num in nums:
        if num in unique_nums:
            return True
        unique_nums.add(num)
    
    return False
~~~

**Pattern:** Hash Set

**Time Complexity:** O(n), where n is the length of the input list

**Space Complexity:** O(n), where n is the length of the input list

## Explanation
To check whether the number is already present in a list, I add the numbers to a set. If the number is already present I return True indicating that duplicate exists else I return False.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 17 ms | 55.13% |
| Memory Used | 33.12 MB | 32.07% |