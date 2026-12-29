# 1480 Running Sum of 1d Array

## Problem
Given nums array, return an array where each element is the sum of everything up to and including that index.

**Link:** https://leetcode.com/problems/running-sum-of-1d-array/

## Solution
~~~java
class Solution {
    public int[] runningSum(int[] nums) {
        int length = nums.length;
        int[] result = new int[length];

        result[0] = nums[0];

        for (int i=1; i < length; i++) {
            result[i] = result[i-1] + nums[i];
        }

        return result;
    }
}
~~~

**Pattern:** Array Traversal / Prefix Sum

**Time Complexity:** O(n)

**Space Complexity:** O(n) for the output list

## Explanation
In this problem we had to return the array of numbers which were sum of all the previous elements and current element.

I first initialized the result array with the fixed size as that of nums array, and since the first element does not have any previous element it would be same element as the one in nums array.

After that I looped over the nums array from the previous element and added the sum of all the previous elements present in the previous index of result array and added the current element in the nums array to get the value for the current element and appended the same.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 0ms | 100.00% |
| Memory Used | 43.98MB | 29.77% |