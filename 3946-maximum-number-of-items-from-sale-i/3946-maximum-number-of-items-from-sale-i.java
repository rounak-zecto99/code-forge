import java.util.Arrays;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }

        // dp[b] = maximum items from first purchases
        // using at most b budget
        int[] dp = new int[budget + 1];

        for (int i = 0; i < n; i++) {

            int factor = items[i][0];
            int price = items[i][1];

            // Reward from activating this item type:
            // first purchased copy + all free copies
            int count = 0;

            for (int j = 0; j < n; j++) {
                if (items[j][0] % factor == 0) {
                    count++;
                }
            }

            // 0/1 knapsack: activate this type at most once
            for (int b = budget; b >= price; b--) {
                dp[b] = Math.max(
                    dp[b],
                    dp[b - price] + count
                );
            }
        }

        // Spend the remaining budget on the cheapest item
        int answer = 0;

        for (int b = 0; b <= budget; b++) {
            int remaining = budget - b;

            int total = dp[b] + remaining / minPrice;

            answer = Math.max(answer, total);
        }

        return answer;
    }
}