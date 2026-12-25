# 0283 Move Zeroes
## Problem
Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.

Note that you must do this in-place without making a copy of the array.

**Link:** https://leetcode.com/problems/move-zeroes/

## Solution

~~~py
def moveZeroes(nums: list[int]) -> None:
    i, j = 0, 0
    
    while (i < len(nums)):
        if (nums[i] != 0):
            nums[i], nums[j] = nums[j], nums[i]
            j += 1
        i += 1
    
    return
~~~

**Pattern:** Two Pointers

**Time Complexity:** O(n)

**Space Complexity:** O(1)

## Explanation
To solve this problem I used two pointers, one traversing the entire list while the other kept track of the zeros. When whenever I found a non zero element I swapped it with the 0 and moved the second pointer by 1.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 4 ms | 69.32% |
| Memory Used | 20.37 MB | 51.33% |