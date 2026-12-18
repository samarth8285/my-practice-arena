# Pattern: Hash Table
# Time: O(n), Space: O(n) where n is the length of the unique characters in the string

def isAnagram(s: str, t: str) -> bool:
    if len(s) != len(t):
        return False
    
    char_dict_of_s = {}

    for char in s:
        if char in char_dict_of_s:
            char_dict_of_s[char] += 1
        else:
            char_dict_of_s[char] = 1
    
    for char in t:
        if char in char_dict_of_s and char_dict_of_s[char] > 0:
            char_dict_of_s[char] -= 1
        else:
            return False
    
    return True
