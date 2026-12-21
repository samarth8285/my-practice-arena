# Pattern: Hash Table
# Time: O(n), Space: O(n)

def twoSum(nums: list[int], target: int) -> list[int]:
    second_half = {}

    for i, num in enumerate(nums):
        if num in second_half:
            return [second_half[num], i]
        
        second_num = target - num
        second_half[second_num] = i
    
    return [-1, -1]