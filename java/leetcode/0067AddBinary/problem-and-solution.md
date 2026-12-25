# 0067 Add Binary
## Problem
Given two binary strings a and b, return their sum as a binary string.

**Link:** https://leetcode.com/problems/add-binary/

## Solution

~~~java
class Solution {
    public String addBinary(String a, String b) {
        int n = a.length(), m = b.length();
        int i = n-1, j = m-1;
        char remainder = '0';
        StringBuilder result = new StringBuilder();

        while(i >= 0 && j >= 0){
            char aBit = a.charAt(i), bBit = b.charAt(j);
            if(remainder == '1'){
                if ((aBit == '1' && bBit == '0') || (aBit == '0' && bBit == '1')){
                    remainder = '1';
                    result.append("0");
                }else if(aBit == '1' && bBit == '1'){
                    remainder = '1';
                    result.append("1");
                }else{
                    remainder = '0';
                    result.append("1");
                }
            }else{
                if ((aBit == '1' && bBit == '0') || (aBit == '0' && bBit == '1')){
                    remainder = '0';
                    result.append("1");
                }else if(aBit == '1' && bBit == '1'){
                    remainder = '1';
                    result.append("0");
                }else{
                    remainder = '0';
                    result.append("0");
                }
            }
            
            i-= 1;
            j -= 1;
        }

        while (i >= 0){
            char aBit = a.charAt(i);
            if(aBit == '1' && remainder == '1'){
                remainder = '1';
                result.append("0");
            }else if(aBit == '0' && remainder == '0'){
                remainder = '0';
                result.append("0");
            }else{
                remainder = '0';
                result.append("1");
            }
            i -= 1;
        }

        while (j >= 0){
            char bBit = b.charAt(j);
            if(bBit == '1' && remainder == '1'){
                remainder = '1';
                result.append("0");
            }else if(bBit == '0' && remainder == '0'){
                remainder = '0';
                result.append("0");
            }else{
                remainder = '0';
                result.append("1");
            }
            j -= 1;
        }

        if (remainder == '1'){
            result.append(remainder);
        }

        return result.reverse().toString();
    }
}
~~~

**Pattern:** Two Pointers

**Time Complexity:** O(max(n, m)), where n is the length of a and m is the length of b

**Space Complexity:** O(max(n, m)), the space used to store the result

## Explanation
To solve this problem I traversed through both the String in reverse and applied binary addition and stored the result in another StringBuilder. Once either one ended I traversed through the other, and at the end if I had any remainder left I added it to the result. Since the result was built in reverse I used the reverse function before returning the result.

Binary Addition is as follows:
| Num 1 | Num 2 | Result |
| :--: | :--: | :--: |
| 0 | 0 | 0 |
| 1 | 0 | 1 |
| 0 | 1 | 1 |
| 1 | 1 | 0 |

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 2 ms | 89.74% |
| Memory Used | 43.28 MB | 21.32% |