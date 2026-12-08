// Pattern: Array Concatenation
// Time: O(n), Space: O(n) for the output array

class Solution {
    public int[] getConcatenation(int[] nums) {
        int nums_length = nums.length;

        int new_nums[] = new int[nums_length * 2];

        for (int i = 0; i < nums_length; i++){
            new_nums[i] = nums[i];
            new_nums[nums_length + i] = nums[i];
        }

        return new_nums;
    }
}