class Solution {
    int[] factorsDiv;
    int[] taken;
    int[][][] dp;

    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        dp = new int[n][budget + 1][2];

        for (int[][] arr : dp) {
            for (int[] row : arr) {
                Arrays.fill(row, -1);
            }
        }

        factorsDiv = new int[n];
        taken = new int[n];

        for (int i = 0; i < n; i++) {
            int count = 0;
            int fact1 = items[i][0];

            if (fact1 == 1) {
                factorsDiv[i] = n - 1;
                continue;
            }
            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % fact1 == 0) {
                    count++;
                }
            }
            factorsDiv[i] = count;
        }

        // System.out.println(Arrays.toString(factorsDiv));
        return helper(items, budget, n - 1);

    }

    public int helper(int[][] items, int budget, int index) {
        if (index < 0 || budget == 0) {
            return 0;
        }

        int state = taken[index];

        if (dp[index][budget][state] != -1) {
            return dp[index][budget][state];
        }

        int noTake = helper(items, budget, index - 1);

        int take = Integer.MIN_VALUE;

        int currentItemPrice = items[index][1];

        if (budget >= currentItemPrice) {

            int bonus = 0;

            if (state == 0) {
                bonus = factorsDiv[index];
            }

            // Save the original state
            taken[index] = 1;

            take = bonus + 1
                    + helper(items, budget - currentItemPrice, index);

            // Restore the original state
            taken[index] = state;
        }

        return dp[index][budget][state] = Math.max(noTake, take);
    }
}