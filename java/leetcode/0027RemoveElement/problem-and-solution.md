# 0027 Remove Element
## Problem
Given an integer array nums and an integer val, remove all occurrences of val in nums in-place. The order of the elements may be changed. Then return the number of elements in nums which are not equal to val.

Consider the number of elements in nums which are not equal to val be k, to get accepted, you need to do the following things:

- Change the array nums such that the first k elements of nums contain the elements which are not equal to val. The remaining elements of nums are not important as well as the size of nums.
- Return k.

**Link:** https://leetcode.com/problems/remove-element/

## Solution

~~~java
class Solution {
    public int removeElement(int[] nums, int val) {
        int j = 0;

        for (int i = 0; i < nums.length; i++){
            if (nums[i] != val) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j += 1;
            }
        }

        return j;
    }
}
~~~

**Pattern:** Two Pointers

**Time Complexity:** O(n) where n is the length of the array

**Space Complexity:** O(1)

## Explanation

To solve this problem we had to use in-place swapping, thus I used a variable to store the position of the correct in a variable and looped through each number and checked if the value is not matching the value to be removed if no, then we keep the correct pointer in the same place and move the other pointer ahead. If yes then we swap the values with the correct position and current position and move the correct pointer ahead.

At the end returning the correct pointer value which depicts the length of the result array without creating another array.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 0 ms | 100.00% |
| Memory Used | 42.78 MB | 84.20% |