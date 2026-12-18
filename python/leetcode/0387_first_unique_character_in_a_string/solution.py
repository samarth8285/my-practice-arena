
# Pattern: Hash Table
# Time: O(n), Space: O(n) where n is the number of unique characters in the string s

def firstUniqChar(s: str) -> int:
    char_map = {}

    for char in s:
        if char in char_map:
            char_map[char] = 0
        else:
            char_map[char] = 1
    
    for i in range(0, len(s)):
        if char_map[s[i]] == 1:
            return i
    
    return -1