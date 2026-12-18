# 0026 Remove Duplicates from Sorted Array
## Problem
You are given an integer array nums sorted in non-decreasing order. Let k be the number of distinct elements in nums.

Your task is to:
- Modify nums in-place so that its first k elements contain each distinct value exactly once, in sorted order.
- Return k.

Only the first k elements of nums are checked. The remaining elements can have any value, and you do not need to change the length of the array.

**Link:** https://leetcode.com/problems/remove-duplicates-from-sorted-array/

## Solution

~~~java
class Solution {
    public int removeDuplicates(int[] nums) {
        int j = 1;
        int lengthOfNums = nums.length;

        for (int i = 1; i < lengthOfNums; i++) {
            if (nums[i] != nums[i-1]){
                nums[j] = nums[i];
                j += 1;
            }
        }
        return j;
    }
}
~~~

**Pattern:** Two Pointers

**Time Complexity:** O(n)

**Space Complexity:** O(1)

## Explanation

We start the at the index 1 assuming the first element to be unique. If the the next element is not unique then then we move the current pointer ahead. If it is unique we just replace the duplicate element with the unique value and increase the unique pointer counter. At the end returning the unique element count as the length of the unique array.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1 ms | 99.70% |
| Memory Used | 46.10 MB | 58.17% | 