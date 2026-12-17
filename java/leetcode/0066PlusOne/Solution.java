// Pattern: Array Manipulation
// Time: O(n), Space: O(1)

class Solution {
    public int[] plusOne(int[] digits) {
        int numberOfDigits = digits.length;
        int remainder = 0;
        int toBeIncrementedBy = 1;

        for (int i = numberOfDigits-1; i >= 0; i--){
            int temp = digits[i] + toBeIncrementedBy;
            if (temp >= 10){
                digits[i] = temp % 10;
                remainder = 1;
            } else {
                digits[i] = temp;
                remainder = 0;
            }
            toBeIncrementedBy = remainder;
        }

        if (remainder == 0) {
            return digits;
        }else {
            int[] result = new int[numberOfDigits+1];
            result[0] = remainder;
            System.arraycopy(digits, 0, result, 1, digits.length);
            return result;
        }
    }
}