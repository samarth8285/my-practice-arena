// Pattern: Two Pointers
// Time: O(n) where n is the length of the array, Space: O(1)

class Solution {
    public int removeElement(int[] nums, int val) {
        int j = 0;

        for (int i = 0; i < nums.length; i++){
            if (nums[i] != val) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j += 1;
            }
        }

        return j;
    }
}