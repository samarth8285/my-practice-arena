# Pattern: Hash Map and Heap
# Time: O(n log k), Space: O(n), where n is the length of nums and k is the number of top frequent elements to return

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