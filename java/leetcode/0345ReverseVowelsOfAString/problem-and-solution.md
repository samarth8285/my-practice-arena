# 0345 Reverse Vowels of a String
## Problem
Given a string s, reverse only all the vowels in the string and return it.

The vowels are 'a', 'e', 'i', 'o', and 'u', and they can appear in both lower and upper cases, more than once.

**Link:** https://leetcode.com/problems/reverse-vowels-of-a-string/

## Solution

~~~java
class Solution {
    private static boolean isVowel(char c){
        return switch (c) {
            case 'a', 'e', 'i', 'o', 'u', 'A', 'E','I', 'O','U' -> true;
            default -> false;
        };
    }
    public String reverseVowels(String s) {
        StringBuilder result = new StringBuilder(s);
        int i = 0, j = s.length()-1;

        while(i < j){
            char charAtI = s.charAt(i), charAtJ = s.charAt(j);
            boolean isIVowel = isVowel(charAtI), isJVowel = isVowel(charAtJ);
            if (isIVowel && isJVowel){
                result.setCharAt(i, charAtJ);
                result.setCharAt(j, charAtI);
                i += 1;
                j -= 1;
            } else if(!isIVowel){
                i += 1;
            } else {
                j -= 1;
            }
        }
        return result.toString();
    }
}
~~~

**Pattern:** Two Pointers

**Time Complexity:** O(n)

**Space Complexity:** O(n)

## Explanation
I traversed the string from both the ends and updated only when I found vowels at both the end else I moved the pointer which had a consonant.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 3 ms | 84.77% |
| Memory Used | 45.61 MB | 90.88% |