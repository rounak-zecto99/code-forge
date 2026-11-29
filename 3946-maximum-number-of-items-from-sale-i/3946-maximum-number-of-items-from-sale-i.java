class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int minPrice = Integer.MAX_VALUE;
        int maxfactor = 1;

        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
            maxfactor = Math.max(maxfactor, item[0]);
        }

        int []freq = new int[maxfactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        int[] reward = new int[maxfactor + 1];

        for (int factor = 1; factor <= maxfactor; factor++) {
            for (int multiple = factor; multiple <= maxfactor; multiple += factor) {
                reward[factor] += freq[multiple];
            }
        }

        int[] dp = new int[budget + 1];

        for (int i = 0; i < n; i++) {

            int price = items[i][1];
            int rewards = reward[items[i][0]];

            for (int b = budget; b >= price; b--) {
                dp[b] = Math.max(dp[b], dp[b - price] + rewards);
            }
        }

        int answer = 0;

        for (int i = 0; i <= budget; i++) {
            int remaining = budget - i;

            answer = Math.max(answer, dp[i] + remaining / minPrice);
        }
        return answer;
    }
}