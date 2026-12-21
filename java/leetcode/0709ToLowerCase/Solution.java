// Pattern: String Manipulation
// Time: O(n), Space: O(n)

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