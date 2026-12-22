# 1108 Defanging an IP Address
## Problem
Given a valid (IPv4) IP address, return a defanged version of that IP address.
A defanged IP address replaces every period "." with "[.]".

**Link:** https://leetcode.com/problems/defanging-an-ip-address/

## Solution

~~~java
class Solution {
    public String defangIPaddr(String address) {
        String[] newAddressChars = new String[address.length()];
        for (int i = 0; i < address.length(); i++){
            String c = String.valueOf(address.charAt(i));
            if (c.equals(".")){
                newAddressChars[i] = "[.]";
            } else {
                newAddressChars[i] = c;
            }
        }

        return String.join("",newAddressChars);
    }
}
~~~

**Pattern:** String Manipulation

**Time Complexity:** O(n)

**Space Complexity:** O(n)

## Explanation
I traversed through the String, whenever I found the period I appended "[.]" else I appended the same char in the String format to the array. And before returning the result I joined the String array.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1 ms | 17.04% |
| Memory Used | 42.28 MB | 58.99% |
