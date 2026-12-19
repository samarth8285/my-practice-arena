# 0053 Maximum Subarray
## Problem
Given an integer array nums, find the subarray with the largest sum, and return its sum.

**Link:** https://leetcode.com/problems/maximum-subarray/

## Solution

~~~java
class Solution {
    public int maxSubArray(int[] nums) {
        if (nums.length == 1){
            return nums[0];
        }

        int sumOfSubArray = 0;
        int maxSumOfSubArray = Integer.MIN_VALUE;

        for(int num : nums) {
            if ((num + sumOfSubArray) > num){
                sumOfSubArray += num;
            } else {
                sumOfSubArray = num;
            }
            maxSumOfSubArray = Math.max(sumOfSubArray, maxSumOfSubArray);
        }

        return maxSumOfSubArray;
    }
}
~~~

**Pattern:** Divide and Conquer

**Time Complexity:** O(n)

**Space Complexity:** O(1)

## Explanation

I had two options whether to chose a single element or add it in the subarray. By comparing which has a higher value that is the element or sum of sub array elements I made the choice. I saved the max value sum in a separate variable so that we can inspect other combinations.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1 ms | 100.00% |
| Memory Used | 76.89 MB | 28.37% |