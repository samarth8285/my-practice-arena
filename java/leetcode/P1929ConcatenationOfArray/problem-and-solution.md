# 1929 Concatenation of Array

## Problem
The problem: given nums of length n, return an array of length 2n where ans[i] == nums[i] and ans[i + n] == nums[i]

**Link:** https://leetcode.com/problems/concatenation-of-array/

## Solution

~~~java
class Solution {
    public int[] getConcatenation(int[] nums) {
        int nums_length = nums.length;

        int new_nums[] = new int[nums_length * 2];

        for (int i = 0; i < nums_length; i++){
            new_nums[i] = nums[i];
            new_nums[nums_length + i] = nums[i];
        }

        return new_nums;
    }
}
~~~

**Pattern:** Array Concatenation

**Time Complexity:** O(n)

**Space Complexity:** O(n), output array

## Explanation
In this problem I had to combine single array such that it repeats itself.

To address this problem I created a new empty array for double the size and filled the element at index and index + original array length with the element at the index in the original array.


## Results

Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1ms | 97.77% |
| Memory Used | 46.97MB | 16.46% |