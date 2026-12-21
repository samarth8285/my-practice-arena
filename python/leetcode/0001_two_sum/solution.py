# Pattern: Hash Table
# Time: O(n), Space: O(n)

def twoSum(nums: list[int], target: int) -> list[int]:
    complement = {}

    for i, num in enumerate(nums):
        if num in complement:
            return [complement[num], i]
        
        second_num = target - num
        complement[second_num] = i
    
    return [-1, -1]