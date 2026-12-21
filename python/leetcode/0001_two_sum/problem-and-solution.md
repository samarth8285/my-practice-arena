# 0001 Two Sum
## Problem
You are given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

You may assume that each input would have exactly one solution, and you may not use the same element twice.


**Link:** https://leetcode.com/problems/two-sum/

## Solution

~~~py
def twoSum(nums: list[int], target: int) -> list[int]:
    second_half = {}

    for i, num in enumerate(nums):
        if num in second_half:
            return [second_half[num], i]
        
        second_num = target - num
        second_half[second_num] = i
    
    return [-1, -1]
~~~

**Pattern:** Hash Table

**Time Complexity:** O(n)

**Space Complexity:** O(n)

## Explanation
I stored the difference between a number and the target, if any number matched that value then the pair exists and I return the indices, else returning the pair of -1 to indicate the absence of pair of numbers.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 0 ms | 100.00% |
| Memory Used | 20.95 MB | 7.42% |