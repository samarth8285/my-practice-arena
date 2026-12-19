// Pattern Divide and Conquer
// Time: O(n), Space: O(1)

class Solution {
    public int maxSubArray(int[] nums) {
        if (nums.length == 1){
            return nums[0];
        }

        int sumOfSubArray = 0;
        int maxSumOfSubArray = Integer.MIN_VALUE;

        for(int num : nums) {
            if ((num + sumOfSubArray) > num){
                sumOfSubArray += num;
            } else {
                sumOfSubArray = num;
            }
            maxSumOfSubArray = Math.max(sumOfSubArray, maxSumOfSubArray);
        }

        return maxSumOfSubArray;
    }
}