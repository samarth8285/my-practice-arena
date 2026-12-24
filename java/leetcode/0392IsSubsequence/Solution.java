// Pattern: String Traversal
// Time: O(n) where n is the length of string t, Space: O(1)

class Solution {
    public boolean isSubsequence(String s, String t) {
        int m = s.length(), n = t.length();

        if (m > n) {
            return false;
        }

        int i = 0, j = 0;

        while (i < n && j < m) {
            if (s.charAt(j) == t.charAt(i)){
                j += 1;
            }
            i += 1;
        }

        return (j == m);
    }
}