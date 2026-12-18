// Pattern: Two Pointers
// Time: O(n), Space: O(1)

class Solution {
    public int removeDuplicates(int[] nums) {
        int j = 1;
        int lengthOfNums = nums.length;

        for (int i = 1; i < lengthOfNums; i++) {
            if (nums[i] != nums[i-1]){
                nums[j] = nums[i];
                j += 1;
            }
        }
        return j;
    }
}