class Solution {
    int[][] dp;

    public int longestIdealString(String s, int k) {
        int n = s.length();

        dp = new int[n][26 + 1];

        for (int[] ar : dp)
            Arrays.fill(ar, -1);

        return helper(s, k, -1, 0);
    }

    public int helper(String s, int k, int prev, int index) {

        if (index == s.length()) {
            return 0;
        }

        int cur = s.charAt(index) - 'a';

        if (dp[index][prev + 1] != -1) {
            return dp[index][prev + 1];
        }

        int noTake = 0 + helper(s, k, prev, index + 1);

        int Take = Integer.MIN_VALUE;

        if (prev == -1 || Math.abs(prev - cur) <= k) {
            Take = 1 + helper(s, k, cur, index + 1);
        }
        return dp[index][prev + 1] = Math.max(noTake, Take);
    }

}