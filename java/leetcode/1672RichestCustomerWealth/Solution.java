// Pattern: 2D array, iteration
// Time: O(n x m), Space: O(1)

class Solution {
    public int maximumWealth(int[][] accounts) {
        int maxAccountValue = 0;

        for (int i = 0; i < accounts.length; i++) {
            int tempAccountValue = 0;
            for (int j = 0; j < accounts[i].length; j++) {
                tempAccountValue += accounts[i][j];
            }
            maxAccountValue = maxAccountValue < tempAccountValue ? tempAccountValue : maxAccountValue;
        }

        return maxAccountValue;
    }
}