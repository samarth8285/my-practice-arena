# 1672 Richest Customer Wealth

## Problem
You are given an m x n integer grid accounts where accounts[i][j] is the amount of money the i​​​​​​​​​​​th​​​​ customer has in the j​​​​​​​​​​​th​​​​ bank. Return the wealth that the richest customer has.

A customer's wealth is the amount of money they have in all their bank accounts. The richest customer is the customer that has the maximum wealth.

**Link:** https://leetcode.com/problems/richest-customer-wealth/

## Solution

~~~java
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
~~~

**Pattern:** 2D array, iteration

**Time Complexity:** O(n x m)

**Space Complexity:** O(1)

## Explanation

To solve this problem I iterated over every single account and calculated the total value, then compared them with the current maximum account value. If found higher I stored that value else moved ahead.

After iterating throughout the accounts, I returned the maximum account value.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
|Runtime | 1ms | 35.38% |
| Memory Used | 44.00MB | 72.20% | 