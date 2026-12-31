// Pattern: Hash Set and Sliding Window
// Time: O(n), n is the length of the stringSpace: O(min(m, n)) where m is the size of the character set and n is the length of the string

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = s.length();
        if (len <= 1){
            return len;
        }

        Set<Character> charSet = new HashSet<>();
        int start = 0, end = 0;
        int result = 0;

        while(end < len){
            char c = s.charAt(end);
            if (charSet.contains(c)){
                char cAtStart = s.charAt(start);
                while(charSet.contains(c)){
                    charSet.remove(cAtStart);
                    start += 1;
                    cAtStart = s.charAt(start);
                }
            }

            charSet.add(c);
            result = Math.max(result, charSet.size());
            end += 1;
        }

        return result;
    }
}