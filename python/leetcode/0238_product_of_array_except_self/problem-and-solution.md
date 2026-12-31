# 0238 Product of Array Except Self
## Problem
Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].

The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.

You must write an algorithm that runs in O(n) time and without using the division operation.

**Link:** https://leetcode.com/problems/product-of-array-except-self/

## Solution

~~~py
def productExceptSelf(nums: list[int]) -> list[int]:
    nums_length = len(nums)
    result = [1] * nums_length
    
    for i in range(1, nums_length):
        result[i] = nums[i-1] * result[i-1]

    suffix = 1

    for i in range(nums_length-1, -1, -1):
        result[i] *= suffix
        suffix *= nums[i]
    
    return result
~~~

**Pattern:** Prefix and Suffix Product

**Time Complexity:** O(n)

**Space Complexity:** O(1), extra (output list not counted)

## Explanation
I calculated the prefix product and stored in the result array, then I traversed the nums array in reverse and started multiplying the suffix to result.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 26 ms | 43.51% |
| Memory Used | 25.31 MB | 62.83% |