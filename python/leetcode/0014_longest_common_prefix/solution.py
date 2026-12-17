# Pattern: Horizontal Scanning
# Time: O(S) where S is the total number of characters, Space: O(1)

def longestCommonPrefix(strs: list[str]) -> str:
    common_prefix = strs[0]

    i = 1
    while i < len(strs):
        s = strs[i]
        j = 0
        size = len(common_prefix) if len(common_prefix) < len(s) else len(s)
        while j < size:
            if common_prefix[j] != s[j]:
                break
            j += 1
        
        i += 1
        
        common_prefix = common_prefix[:j]
    
    return common_prefix