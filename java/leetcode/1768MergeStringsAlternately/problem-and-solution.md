# 1768 Merge Strings Alternately
## Problem
You are given two strings word1 and word2. Merge the strings by adding letters in alternating order, starting with word1. If a string is longer than the other, append the additional letters onto the end of the merged string.

Return the merged string.

**Link:** https://leetcode.com/problems/merge-strings-alternately/

## Solution

~~~java
class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder newWord = new StringBuilder();
        int i = 0, j = 0;
        int lengthOfWord1 = word1.length(), lengthOfWord2 = word2.length();
        
        while (i < lengthOfWord1 && j < lengthOfWord2) {
            newWord.append(word1.charAt(i));
            newWord.append(word2.charAt(j));
            i += 1;
            j += 1;
        }

        while (i < lengthOfWord1) {
            newWord.append(word1.charAt(i));
            i += 1;
        }

        while (j < lengthOfWord2) {
            newWord.append(word2.charAt(j));
            j += 1;
        }

        return newWord.toString();
    }
}
~~~

**Pattern:** String Traversal

**Time Complexity:** O(n + m), where n is the length of word1 and m is the length of word2

**Space Complexity:** O(n + m), where n is the length of word1 and m is the length of word2

## Explanation

To merge the string alternatively I went through each character every time and appended them to the String Builder and only when either one string ended I stopped the loop. If either of the string was pending I traversed through them and then appended them to the String Bulder.
## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1 ms | 97.98% |
| Memory Used | 42.63 MB | 44.03% |