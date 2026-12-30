# 0443 String Compression
## Problem
Given an array of characters chars, compress it using the following algorithm:

Begin with an empty string s. For each group of consecutive repeating characters in chars:
- If the group's length is 1, append the character to s.
- Otherwise, append the character followed by the group's length.

The compressed string s should not be returned separately, but instead, be stored in the input character array chars. Note that group lengths that are 10 or longer will be split into multiple characters in chars.

After you are done modifying the input array, return the new length of the array.

You must write an algorithm that uses only constant extra space.

Note: The characters in the array beyond the returned length do not matter and should be ignored.

**Link:** https://leetcode.com/problems/string-compression/

## Solution

~~~java
class Solution {
    public int compress(char[] chars) {
        int i = 0, j = 0, len = chars.length;
        int count = 0;
        char curr = chars[i];

        while (j <= len){

            if (j < len && curr == chars[j]){
                count += 1;
            } else {
                chars[i] = curr;
                i += 1;
                if (count > 1){
                    char[] digits = String.valueOf(count).toCharArray();
                    for (char digit : digits){
                        chars[i] = digit; 
                        i += 1;
                    }
                }
                if (j < len) {
                    curr = chars[j];
                    count = 1;
                }
            }
            j += 1;
        }

        return i;
    }
}
~~~

**Pattern:** Two Pointers

**Time Complexity:** O(n)

**Space Complexity:** O(1)

## Explanation
I traversed though the array and kept a pointer to update the values whenever new group is encountered, while the second pointer traversed through the array and counted the elements in the group.

I used a variable to keep track of the element in the group if a mismatch is found we update the array with the array with the character and digits of count if greater than 1. If only 1 element is found then we just add the character and move ahead.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1 ms | 99.98% |
| Memory Used | 44.96 MB | 43.60% |