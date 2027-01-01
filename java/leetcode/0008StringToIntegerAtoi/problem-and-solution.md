# 0008 String to Integer (atoi)
## Problem
Implement the myAtoi(string s) function, which converts a string to a 32-bit signed integer.

The algorithm for myAtoi(string s) is as follows:

- Whitespace: Ignore any leading whitespace (" ").
- Signedness: Determine the sign by checking if the next character is '-' or '+', assuming positivity if neither present.
- Conversion: Read the integer by skipping leading zeros until a non-digit character is encountered or the end of the string is reached. If no digits were read, then the result is 0.
- Rounding: If the integer is out of the 32-bit signed integer range [-231, 231 - 1], then round the integer to remain in the range. Specifically, integers less than -231 should be rounded to -231, and integers greater than 231 - 1 should be rounded to 231 - 1.

Return the integer as the final result.

Note:​​​​​​​ You must not use any built-in library function that converts a string to a number (for example, atoi, stoi, Integer.parseInt, int(), parseInt, Number()). Perform the conversion manually.

**Link:** https://leetcode.com/problems/string-to-integer-atoi/

## Solution

~~~java
class Solution {
    public int myAtoi(String s) {
        boolean isNumberEncountered = false, isNegative = false, isSignEncountered = false;
        int num = 0;

        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!isSignEncountered && !isNumberEncountered && c == ' ')
                continue;
            else if (!isSignEncountered && !isNumberEncountered && (c == '-' || c == '+')){
                isNegative = (c == '-');
                isSignEncountered = true;
            }
            else if (Character.isDigit(c)) {
                int digit = c - '0';
                if (num > Integer.MAX_VALUE / 10 || (num == Integer.MAX_VALUE / 10 && digit > Integer.MAX_VALUE % 10)) {
                    return (!isNegative) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                num *= 10;
                num += digit;
                isNumberEncountered = true;
            } else {
                break;
            }
        }

        return isNegative ? -1 * num : num;
    }
}
~~~

**Pattern:** Condition Handling

**Time Complexity:** O(n) where n is the length of the string

**Space Complexity:** O(1)

## Explanation
I created three boolean values to track if the number is going to negative, has the number sequence started, and has the sign of the number already decided.

Then I traversed each and every character under the following conditions:
- The leading spaces will be skipped by the spaces in between the numbers will tend to terminate the loop
- If the nature of the number is already has been decided then the second sign will be again result termination of the loop
- We will keep converting the characters to number until we exceed the limit of Intger values then we return Interger's maximum or minimum based upon the sign of the number.
- If any character apart from digit is encountered I break the loop and return the number along with the sign of the number.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 2 ms | 99.49% |
| Memory Used | 43.05 MB | 85.79% |