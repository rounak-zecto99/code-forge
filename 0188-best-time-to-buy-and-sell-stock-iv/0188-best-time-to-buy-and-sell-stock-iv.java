class Solution {
    int[][][] dp;

    public int maxProfit(int k, int[] prices) {
        int n = prices.length;

        dp = new int[n][2][k + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return helper(prices, 0, false, k);
    }

    public int helper(int[] prices, int index, boolean holding, int cap) {
        if (index == prices.length || cap == 0)
            return 0;

        int state = holding ? 1 : 0;

        if (dp[index][state][cap] != -1)
            return dp[index][state][cap];

        int skip = helper(prices, index + 1, holding, cap);

        int take;

        if (holding) {
            // Sell
            take = prices[index] +
                   helper(prices, index + 1, false, cap - 1);
        } else {
            // Buy
            take = -prices[index] +
                   helper(prices, index + 1, true, cap);
        }

        return dp[index][state][cap] = Math.max(skip, take);
    }
}