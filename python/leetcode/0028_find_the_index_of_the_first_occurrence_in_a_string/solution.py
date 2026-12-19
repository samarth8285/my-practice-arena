# Pattern: Brute force string matching (two pointers with backtracking)
# Time: O(n·m), Space: O(1)  where n = len(haystack), m = len(needle)

def strStr(haystack: str, needle: str) -> int:
    if len(needle) > len(haystack):
        return -1
    
    found_from_index = -1
    i, j = 0, 0

    while (i < len(haystack)) and (j < len(needle)):
        if haystack[i] != needle[j]:
            i = found_from_index if found_from_index != -1 else i
            found_from_index = -1
            j = 0
        else:
            found_from_index = i if found_from_index == -1 else found_from_index
            j += 1
        i += 1
    
    if j == len(needle):
        return found_from_index

    return -1