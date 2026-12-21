# 0709 To Lower Case
## Problem
Given a string s, return the string after replacing every uppercase letter with the same lowercase letter.

**Link:** https://leetcode.com/problems/to-lower-case/

## Solution

~~~java
class Solution {
    public String toLowerCase(String s) {
        char[] newStringChars = s.toCharArray();
        for (int i = 0; i < s.length(); i++)  {
            char c = newStringChars[i];
            if (c >= 'A' && c <= 'Z' ){
                c += ('a' - 'A');
            }
            newStringChars[i] = c;
        }
        return new String(newStringChars);
    }
}
~~~

**Pattern:** String Manipulation

**Time Complexity:** O(n)

**Space Complexity:** O(n)

## Explanation

To solve this problem I checked each and every one of the character whether they are an upper case letter if yes then I add the difference in ACII values of upper case and lower case 'A' to its ASCII value making it into lower case, if not then I keep it as it is in the character array and returned the joined character array as string.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 0 ms | 100.00% |
| Memory Used | 42.25 MB | 78.97% |