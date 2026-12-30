// Pattern: Two Pointers
// Time: O(n), Space: O(1)

class Solution {
    public int compress(char[] chars) {
        int i = 0, j = 0, len = chars.length;
        int count = 0;
        char curr = chars[i];

        while (j <= len){

            if (j < len && curr == chars[j]){
                count += 1;
            } else {
                chars[i] = curr;
                i += 1;
                if (count > 1){
                    char[] digits = String.valueOf(count).toCharArray();
                    for (char digit : digits){
                        chars[i] = digit; 
                        i += 1;
                    }
                }
                if (j < len) {
                    curr = chars[j];
                    count = 1;
                }
            }
            j += 1;
        }

        return i;
    }
}