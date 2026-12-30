# 0347 Top K Frequent Elements
## Problem
Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.

**Link:** https://leetcode.com/problems/top-k-frequent-elements/

## Solution

~~~py
import heapq

def topKFrequent(nums: list[int], k: int) -> list[int]:
    num_count = {}

    for num in nums:
        if num not in num_count:
            num_count[num] = 1
        else:
            num_count[num] += 1
    
    num_count_heap = []
    
    for key, value in num_count.items():
        if (len(num_count_heap) > k):
            heapq.heappop(num_count_heap)
        
        heapq.heappush(num_count_heap, (value, key))

    if (len(num_count_heap) > k):
            heapq.heappop(num_count_heap)

    return [pair[1] for pair in num_count_heap]
~~~

**Pattern:** Hash Map and Heap

**Time Complexity:** O(n log k), where n is the length of nums and k is the number of top frequent elements to return

**Space Complexity:** O(n)

## Explanation
I first counted the frequency of each element and stored them in a dictionary. Then I pushed the frequency and element in a min heap, and when ever the size exceed the limit K I popped one pair out. At the end I traversed through the heap and got the elements as a result.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 3 ms | 93.00 % |
| Memory Used | 21.30 MB | 100.00% |