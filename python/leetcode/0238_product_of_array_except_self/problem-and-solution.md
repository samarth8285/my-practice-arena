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
    prefix_product, sufix_product = [1] * nums_length, [1] * nums_length
    
    for i in range(1, nums_length):
        prefix_product[i] = nums[i-1] * prefix_product[i-1]

    for i in range(nums_length-2, -1, -1):
        sufix_product[i] = nums[i+1] * sufix_product[i+1]

    result = [0] * nums_length

    for i in range(0, nums_length):
        result[i] = (prefix_product[i] * sufix_product[i])
    
    return result
~~~

**Pattern:** Prefix and Suffix Product

**Time Complexity:** O(n)

**Space Complexity:** O(n)

## Explanation

I calculated the product of all the number before and after the current one and stored them in prefix and sufix arrays. To the final result I multipled the prefix and suffix arrays.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 36 ms | 27.58% |
| Memory Used | 27.84 MB | 5.04% |