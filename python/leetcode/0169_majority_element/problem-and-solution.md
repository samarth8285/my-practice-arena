# 0169 Majority Element
## Problem
Given an array nums of size n, return the majority element.

The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.

**Link:** https://leetcode.com/problems/majority-element/

## Solution

~~~py
def majorityElement(nums: list[int]) -> int:
    num_count = {}
    majority_par = len(nums)//2

    for num in nums:
        if num in num_count:
            num_count[num] += 1
        else:
            num_count[num] = 1
    
    for key, pair in num_count.items():
        if pair > majority_par:
            return key
    
    return -1
~~~

**Pattern:** Hash Map

**Time Complexity:** O(n)

**Space Complexity:** O(n)

## Explanation
To get the majority element, I counted the number of times the element occurs in the dictionary. Then I iterated over it and returned element whose count exceeds majority count. The last return statement never runs as the problem states that there will always be a element in majority.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 20 ms| 30.17% |
| Memory Used | 21.38 MB | 85.54% |