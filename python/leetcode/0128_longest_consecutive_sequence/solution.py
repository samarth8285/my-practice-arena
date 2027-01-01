# Pattern: Hash Set
# Time: O(n), Space: O(n)

def longestConsecutive(nums: list[int]) -> int:
    nums_set = set(nums)
    longest_len = 0

    for num in nums_set:
        if num-1 not in nums_set:
            next_num = num + 1
            length = 1
            while next_num in nums_set:
                length += 1
                next_num += 1

            longest_len = max(longest_len, length)
    
    return longest_len