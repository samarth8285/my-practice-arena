// Pattern: Two Pointers
// Time: O(n), Space: O(n)

class Solution {
    private static boolean isVowel(char c){
        return switch (c) {
            case 'a', 'e', 'i', 'o', 'u', 'A', 'E','I', 'O','U' -> true;
            default -> false;
        };
    }
    public String reverseVowels(String s) {
        StringBuilder result = new StringBuilder(s);
        int i = 0, j = s.length()-1;

        while(i < j){
            char charAtI = s.charAt(i), charAtJ = s.charAt(j);
            boolean isIVowel = isVowel(charAtI), isJVowel = isVowel(charAtJ);
            if (isIVowel && isJVowel){
                result.setCharAt(i, charAtJ);
                result.setCharAt(j, charAtI);
                i += 1;
                j -= 1;
            } else if(!isIVowel){
                i += 1;
            } else {
                j -= 1;
            }
        }
        return result.toString();
    }
}