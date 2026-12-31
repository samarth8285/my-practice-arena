# 0049 Group Anagrams
## Problem
Given an array of strings strs, group the anagrams together. You can return the answer in any order.

**Link:** https://leetcode.com/problems/group-anagrams/

## Solution

~~~py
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
~~~

**Pattern:** Hash Table

**Time Complexity:** O(n x k), where n is the length of strs and k is the maximum length of a string in strs

**Space Complexity:** O(n x k), where n is the length of strs and k is the maximum length of a string in strs

## Explanation
For each string I counted the number of times the letter occured, and then then I converted the list into a tuple to make it a key and appended all the strings into a list having same tuple value.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 16 ms | 39.09% |
| Memory Used | 23.95 MB | 21.41% |