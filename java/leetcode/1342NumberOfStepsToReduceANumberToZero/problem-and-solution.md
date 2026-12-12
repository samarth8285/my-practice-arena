# 1342 Number of Steps to Reduce a Number to Zero

## Problem
Given an integer num, return the number of steps to reduce it to zero.

In one step, if the current number is even, you have to divide it by 2, otherwise, you have to subtract 1 from it.

**Link:** https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/

## Solution

~~~java
class Solution {
    public int numberOfSteps(int num) {
        int numberOfStepsTaken = 0, temp = num;

        while (temp != 0){
            if (temp % 2 == 0) {
                temp /= 2;
            } else{
                temp -= 1;
            }
            numberOfStepsTaken += 1;
        }

        return numberOfStepsTaken;
    }
}
~~~

**Pattern:** Math

**Time Complexity:** O(logn), where n is input number

**Space Complexity:** O(1)

## Explanation

To get the number of steps required to make the number 0, I first check whether it is even if yes then divide it by 2 and increase the step by 1 else subtract the number by 1 and increase the step by 1.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 0ms | 100.00% |
| Memory Used | 41.49MB | 83.53% |
