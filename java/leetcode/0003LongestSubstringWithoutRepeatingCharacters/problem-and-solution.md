# 0003 Longest Substring Without Repeating Characters
## Problem
Given a string s, find the length of the longest substring without duplicate characters.


**Link:** https://leetcode.com/problems/longest-substring-without-repeating-characters/

## Solution

~~~java
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = s.length();
        if (len <= 1){
            return len;
        }

        Set<Character> charSet = new HashSet<>();
        int start = 0, end = 0;
        int result = 0;

        while(end < len){
            char c = s.charAt(end);
            if (charSet.contains(c)){
                char cAtStart = s.charAt(start);
                while(charSet.contains(c)){
                    charSet.remove(cAtStart);
                    start += 1;
                    cAtStart = s.charAt(start);
                }
            }

            charSet.add(c);
            result = Math.max(result, charSet.size());
            end += 1;
        }

        return result;
    }
}
~~~

**Pattern:** Hash Set and Sliding Window

**Time Complexity:** O(n), n is the length of the string

**Space Complexity:** O(min(m, n)) where m is the size of the character set and n is the length of the string

## Explanation
I travrsed through the array and checked if I have seen the element if not then we add it to the set else we keep popping elements from the set utill we remove the repeating element. At every step I keep calculating the length of unique characters and if it is maximum then I updated the variable.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 71 ms | 24.64% |
| Memory Used | 47.00 MB | 91.39% |