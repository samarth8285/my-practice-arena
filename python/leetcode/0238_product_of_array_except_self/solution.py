# Pattern: Prefix and Suffix Product
# Time: O(n), Space: O(1), extra (output list not counted)

def productExceptSelf(nums: list[int]) -> list[int]:
    nums_length = len(nums)
    result = [1] * nums_length
    
    for i in range(1, nums_length):
        result[i] = nums[i-1] * result[i-1]

    suffix = 1

    for i in range(nums_length-1, -1, -1):
        result[i] *= suffix
        suffix *= nums[i]
    
    return result