# 0121 Best Time to Buy and Sell Stock
## Problem
You are given an array prices where prices[i] is the price of a given stock on the ith day.

You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.

Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.

**Link:** https://leetcode.com/problems/best-time-to-buy-and-sell-stock/

## Solution

~~~java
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
~~~

**Pattern:** Sliding Window

**Time Complexity:** O(n)

**Space Complexity:** O(1)

## Explanation

I first assumed that we are buying the stock on the fist day. Then I iterated over the stock prices, if it went down that was a better day to buy the stock, since we can't make any profit by selling it on the same day thus skipping the calculating the profit.

If the stock price increased, I calculated the profit and stored the maximum value among previous profit value and current one and returned the same.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 1 ms | 99.95% |
| Memory Used | 93.38 MB | 95.08% |