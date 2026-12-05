class Solution {

    public int longestIdealString(String s, int k) {
        int n = s.length();

        int[][] dp = new int[n + 1][27];

        for (int index = n - 1; index >= 0; index--) {

            int cur = s.charAt(index) - 'a';

            for (int prev = -1; prev < 26; prev++) {

                int noTake = dp[index + 1][prev + 1];

                int take = 0;

                if (prev == -1 || Math.abs(prev - cur) <= k) {
                    take = 1 + dp[index + 1][cur + 1];
                }

                dp[index][prev + 1] = Math.max(noTake, take);
            }
        }

        return dp[0][0];
    }
}