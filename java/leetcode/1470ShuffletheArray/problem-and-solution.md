# 1470 Shuffle the Array

## Problem
Given the array nums consisting of 2n elements in the form [x1,x2,...,xn,y1,y2,...,yn].

Return the array in the form [x1,y1,x2,y2,...,xn,yn].

**Link:**

## Solution

~~~java
class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] result = new int[n * 2];
        
        int j = 0;

        for (int i = 0; i < n; i++){
            j = 2 * i;
            result[j] = nums[i];
            result[j+1] = nums[n+i];
        }

        return result;
    }
}
~~~

**Pattern:** Interleaving

**Time Complexity:** O(n)

**Space Complexity:** O(n)

## Explanation

To solve this problem, I iterated the array upto n, while created a variable to store the index of the result array. 

Since we need to update the consecutive positions in the result array the variable will jump 2 at a time. While the nums array will be accessed index i and n+i.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 0ms | 100.00% |
| Memory Used | 46.02MB | 48.93% |