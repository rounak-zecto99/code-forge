class Solution {
    int mod = 1_000_000_007;

    public int numberOfWays(int n, int x) {

        int[] dp = new int[n + 1];
        dp[0] = 1;

        for (int base = 1; ; base++) {

            long power = 1;

            for (int j = 0; j < x; j++) {
                power *= base;

                if (power > n) break;
            }

            if (power > n) break;

            // 0/1 Knapsack: traverse backwards
            for (int sum = n; sum >= power; sum--) {
                dp[sum] = (dp[sum] + dp[sum - (int) power]) % mod;
            }
        }

        return dp[n];
    }
}