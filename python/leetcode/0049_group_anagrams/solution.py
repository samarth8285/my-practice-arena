# Pattern: Hash Table
# Time: O(n * k), Space: O(n * k), where n is the length of strs and k is the maximum length of a string in strs


from collections import defaultdict

def groupAnagrams(strs: list[str]) -> list[list[str]]:
    
    result_dict = defaultdict(list)

    for s in strs:
        character_counts = [0] * 26
        
        for c in s:
            character_counts[ord(c)-ord('a')] += 1
        
        code = tuple(character_counts)
        
        result_dict[code].append(s)

    
    return list(result_dict.values())