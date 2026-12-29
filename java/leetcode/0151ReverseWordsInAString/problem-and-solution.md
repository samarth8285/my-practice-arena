# 0151 Reverse Words in a String
## Problem
Given an input string s, reverse the order of the words.

A word is defined as a sequence of non-space characters. The words in s will be separated by at least one space.

Return a string of the words in reverse order concatenated by a single space.

Notethat s may contain leading or trailing spaces or multiple spaces between two words. The returned string should only have a single space separating the words. Do not include any extra spaces.

**Link:** https://leetcode.com/problems/reverse-words-in-a-string/

## Solution

~~~java
class Solution {
    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder(s);
        int len = s.length();
        int i = 0, j, k = 0;

        for (; k <= len; k++){
            if(k == len || result.charAt(k) == ' '){
                j = k-1;
                while (i < j) {
                    char temp = result.charAt(i);
                    result.setCharAt(i, result.charAt(j));
                    result.setCharAt(j, temp);
                    i += 1;
                    j -= 1;
                }
                i = k+1;
            }
        }

        i = 0;
        j = s.length()-1;
        while (i < j) {
            char temp = result.charAt(i);
            result.setCharAt(i, result.charAt(j));
            result.setCharAt(j, temp);
            i += 1;
            j -= 1;
        }

        return result.toString().trim().replaceAll("\\s+", " ");
    }
}
~~~

**Pattern:** String Manipulation and Two Pointers

**Time Complexity:** O(n) - where n is the length of the input string s

**Space Complexity:** O(n) - where n is the length of the input string s

## Explanation

I first reversed each word inside the string and then reversed the entire string. To remove the extra spaces from the string I used trim and replaceAll built in functions.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 9 ms | 28.51% |
| Memory Used | 44.46 MB | 26.18% |