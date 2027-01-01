// Pattern: Condition Handling
// Time: O(n) where n is the length of the string, Space: O(1)

class Solution {
    public int myAtoi(String s) {
        boolean isNumberEncountered = false, isNegative = false, isSignEncountered = false;
        int num = 0;

        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!isSignEncountered && !isNumberEncountered && c == ' ')
                continue;
            else if (!isSignEncountered && !isNumberEncountered && (c == '-' || c == '+')){
                isNegative = (c == '-');
                isSignEncountered = true;
            }
            else if (Character.isDigit(c)) {
                int digit = c - '0';
                if (num > Integer.MAX_VALUE / 10 || (num == Integer.MAX_VALUE / 10 && digit > Integer.MAX_VALUE % 10)) {
                    return (!isNegative) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                num *= 10;
                num += digit;
                isNumberEncountered = true;
            } else {
                break;
            }
        }

        return isNegative ? -1 * num : num;
    }
}