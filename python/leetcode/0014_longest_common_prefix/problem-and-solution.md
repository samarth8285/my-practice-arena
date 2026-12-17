# 0014 Longest Common Prefix
## Problem
Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string "".

**Link:** https://leetcode.com/problems/longest-common-prefix/

## Solution

~~~py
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
~~~

**Pattern:** Horizontal Scanning

**Time Complexity:** O(S), where S is the total number of characters

**Space Complexity:** O(1)

## Explanation
To solve this problem, I first assumed the first string in the list would be the longest common prefix. Then I started iterating the list and compared the charater of the current string and the longest common prefix. I stopped it when there was a mismatch and replaced it with substring up until the matching characters.


## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1 ms | 37.30% |
| Memory Used | 19.38 MB | 6.81% |
