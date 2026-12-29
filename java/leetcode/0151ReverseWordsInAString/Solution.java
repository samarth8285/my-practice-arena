// Pattern: String Manipulation and Two Pointers
// Time: O(n), Space: O(n) - where n is the length of the input string s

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