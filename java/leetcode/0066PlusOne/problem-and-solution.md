# 0066 Plus One
## Problem
You are given a large integer represented as an integer array digits, where each digits[i] is the ith digit of the integer. The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading 0's.

Increment the large integer by one and return the resulting array of digits.

**Link:** https://leetcode.com/problems/plus-one/

## Solution

~~~java
class Solution {
    public int[] plusOne(int[] digits) {
        int numberOfDigits = digits.length;
        int remainder = 0;
        int toBeIncrementedBy = 1;

        for (int i = numberOfDigits-1; i >= 0; i--){
            int temp = digits[i] + toBeIncrementedBy;
            if (temp >= 10){
                digits[i] = temp % 10;
                remainder = 1;
            } else {
                digits[i] = temp;
                remainder = 0;
            }
            toBeIncrementedBy = remainder;
        }

        if (remainder == 0) {
            return digits;
        }else {
            int[] result = new int[numberOfDigits+1];
            result[0] = remainder;
            System.arraycopy(digits, 0, result, 1, digits.length);
            return result;
        }
    }
}
~~~

**Pattern:** Array Manipulation

**Time Complexity:** O(n)

**Space Complexity:** O(1)

## Explanation
To solve this problem, I iterated the array in reverse order and added 1 to the last element and then the remainder if any.

Even after iterating the complete array, the remainder was not 0, then I created a new array result and added the remainder as its first element and copied rest of the original array.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 0ms | 100.00% |
| Memory Used | 42.64MB | 84.47% |
