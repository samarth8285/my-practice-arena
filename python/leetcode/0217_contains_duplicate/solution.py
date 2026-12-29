# Pattern: Hash Set
# Time: O(n), where n is the length of the input list, Space: O(n), where n is the length of the input list

def containsDuplicate(nums: list[int]) -> bool:
    unique_nums = set()

    for num in nums:
        if num in unique_nums:
            return True
        unique_nums.add(num)
    
    return False