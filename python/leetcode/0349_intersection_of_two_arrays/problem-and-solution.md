# 0349 Intersection of Two Arrays
## Problem
Given two integer arrays nums1 and nums2, return an array of their intersection. Each element in the result must be unique and you may return the result in any order.

**Link:** https://leetcode.com/problems/intersection-of-two-arrays/

## Solution

~~~py
def intersection(nums1: list[int], nums2: list[int]) -> list[int]:
    nums1.sort()
    nums2.sort()
    intersection_nums = set()
    i, j = 0, 0
    n, m = len(nums1), len(nums2)

    while (i < n and j < m):
        if nums1[i] == nums2[j]:
            intersection_nums.add(nums1[i])
            i += 1
            j += 1
        elif nums1[i] > nums2[j]:
            j += 1
        else:
            i += 1

    return list(intersection_nums)
~~~

**Pattern:** Hash Set and Sorting

**Time Complexity:** O(nlogn + mlogm)

**Space Complexity:** O(min(n, m))

## Explanation
I sorted the arrays and traversed them until one was completly traversed. If found any match, then it is added to a hash set, and moved to the next element. If any of the element is greater then we move to the next element of the array.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1 ms | 41.72% |
| Memory Used | 19.25 MB | 39.58% |