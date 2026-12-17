
class Solution {

    int[][] dp;
    int m, n;

    public int calculateMinimumHP(int[][] dungeon) {

        m = dungeon.length;
        n = dungeon[0].length;

        dp = new int[m][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return helper(dungeon, 0, 0);
    }

    public int helper(int[][] dungeon, int row, int col) {

        if (row == m - 1 && col == n - 1) {
            return Math.max(1, 1 - dungeon[row][col]); // how much health do i need to guarantee to finish dungeon
        }

        if (dp[row][col] != -1) {
            return dp[row][col];
        }

        int right = Integer.MAX_VALUE;
        int down = Integer.MAX_VALUE;

        if (col < n - 1 ) {
            right = helper(dungeon, row, col + 1);
        }

        if (row < m - 1) {
            down = helper(dungeon, row + 1, col);
        }

        int need = Math.min(right, down);

        return dp[row][col] = Math.max(1, need - dungeon[row][col]);
    }
}
