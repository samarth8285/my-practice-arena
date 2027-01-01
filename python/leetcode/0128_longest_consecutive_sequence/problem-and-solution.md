# 0128 Longest Consecutive Sequence
## Problem
Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.

You must write an algorithm that runs in O(n) time.

**Link:** https://leetcode.com/problems/longest-consecutive-sequence/

## Solution

~~~py
def longestConsecutive(nums: List[int]) -> int:
    nums_set = set(nums)
    longest_len = 0

    for num in nums_set:
        if num-1 not in nums_set:
            next_num = num + 1
            length = 1
            while next_num in nums_set:
                length += 1
                next_num += 1

            longest_len = max(longest_len, length)
    
    return longest_len
~~~

**Pattern:** Hash Set

**Time Complexity:** O(n)

**Space Complexity:** O(n)

## Explanation
Firstly, I converted the entire list to hash set to get unique elements. Then I looped over them and if the one less than the current number existed then I just skipped the current number and if not then current is the smallest and I kept on checking for the next value in the sequence, and updating the longest value with the max length. Lastly returning the max length of a sequence inside the list. 

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 50 ms | 62.70% |
| Memory Used | 34.45 MB | 96.08% |