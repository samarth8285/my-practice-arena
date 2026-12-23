# Pattern: Hash Map
# Time: O(n), Space: O(n)

def majorityElement(nums: list[int]) -> int:
    num_count = {}
    majority_par = len(nums)//2

    for num in nums:
        if num in num_count:
            num_count[num] += 1
        else:
            num_count[num] = 1
    
    for key, pair in num_count.items():
        if pair > majority_par:
            return key
    
    return -1