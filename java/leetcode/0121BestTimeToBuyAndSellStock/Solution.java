// Pattern: Sliding Window
// Time: O(n), Space: O(1)

class Solution {
    public int maxProfit(int[] prices) {
        int buy = prices[0];
        int profit = 0;
        for (int price : prices) {
            if (price < buy) {
                buy = price;
                continue;
            }
            profit = Math.max(profit, (price - buy));
        }

        return profit;
    }
}