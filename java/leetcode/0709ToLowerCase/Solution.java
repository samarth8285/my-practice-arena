// Pattern: String Manipulation
// Time: O(n), Space: O(n)

class Solution {
    public String toLowerCase(String s) {
        char[] newStringChars = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z' ){
                c += ('a' - 'A');
            }
            newStringChars[i] = c;
        }
        return new String(newStringChars);
    }
}