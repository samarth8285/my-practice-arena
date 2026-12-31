# Pattern: Prefix and Suffix Product
# Time: O(n), Space: O(n)

def productExceptSelf(nums: list[int]) -> list[int]:
    nums_length = len(nums)
    prefix_product, sufix_product = [1] * nums_length, [1] * nums_length
    
    for i in range(1, nums_length):
        prefix_product[i] = nums[i-1] * prefix_product[i-1]

    for i in range(nums_length-2, -1, -1):
        sufix_product[i] = nums[i+1] * sufix_product[i+1]

    result = [0] * nums_length

    for i in range(0, nums_length):
        result[i] = (prefix_product[i] * sufix_product[i])
    
    return result