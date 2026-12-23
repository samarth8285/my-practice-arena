// Pattern: String Traversal
// Time: O(n + m), where n is the length of word1 and m is the length of word2, Space: O(n + m), where n is the length of word1 and m is the length of word2

class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder newWord = new StringBuilder();
        int i = 0, j = 0;
        int lengthOfWord1 = word1.length(), lengthOfWord2 = word2.length();
        
        while (i < lengthOfWord1 && j < lengthOfWord2) {
            newWord.append(word1.charAt(i));
            newWord.append(word2.charAt(j));
            i += 1;
            j += 1;
        }

        while (i < lengthOfWord1) {
            newWord.append(word1.charAt(i));
            i += 1;
        }

        while (j < lengthOfWord2) {
            newWord.append(word2.charAt(j));
            j += 1;
        }

        return newWord.toString();
    }
}