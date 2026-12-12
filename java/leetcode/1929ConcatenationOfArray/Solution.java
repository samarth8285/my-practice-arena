// Pattern: Array Concatenation
// Time: O(n), Space: O(n) for the output array

class Solution {
    public int[] getConcatenation(int[] nums) {
        int numsLength = nums.length;

        int[] newNums = new int[numsLength * 2];

        for (int i = 0; i < numsLength; i++){
            newNums[i] = nums[i];
            newNums[numsLength + i] = nums[i];
        }

        return newNums;
    }
}