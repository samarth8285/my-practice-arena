// Pattern Kadane's Algorithm
// Time: O(n), Space: O(1)

class Solution {
    public int maxSubArray(int[] nums) {
        int sumOfSubArray = 0;
        int maxSumOfSubArray = Integer.MIN_VALUE;

        for(int num : nums) {
            sumOfSubArray = Math.max(num, sumOfSubArray + num);
            maxSumOfSubArray = Math.max(sumOfSubArray, maxSumOfSubArray);
        }

        return maxSumOfSubArray;
    }
}