# Pattern: Hash Table
# Time: O(n), Space: O(n)

def twoSum(nums: list[int], target: int) -> list[int]:
    compliment = {}

    for i, num in enumerate(nums):
        if num in compliment:
            return [compliment[num], i]
        
        second_num = target - num
        compliment[second_num] = i
    
    return [-1, -1]