// Pattern: Interleaving
// Time: O(n), Space: O(n)

class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] result = new int[n * 2];

        for (int i = 0; i < n; i++){
            int j = 2 * i;
            result[j] = nums[i];
            result[j+1] = nums[n+i];
        }

        return result;
    }
}