import java.util.*;

class Solution {
    boolean[][] vis;

    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        vis = new boolean[m][n];

        List<int[]> list = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1 && !vis[i][j]) {
                    int[] ar = {i, j, i, j};

                    dfs(ar, land, i, j);

                    list.add(ar);
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }

    void dfs(int[] ar, int[][] land, int row, int col) {
        if (land[row][col] == 0 || vis[row][col]) {
            return;
        }

        vis[row][col] = true;

        ar[0] = Math.min(ar[0], row);
        ar[1] = Math.min(ar[1], col);
        ar[2] = Math.max(ar[2], row);
        ar[3] = Math.max(ar[3], col);

        if (row > 0 && !vis[row - 1][col])
            dfs(ar, land, row - 1, col);

        if (col > 0 && !vis[row][col - 1])
            dfs(ar, land, row, col - 1);

        if (row + 1 < land.length && !vis[row + 1][col])
            dfs(ar, land, row + 1, col);

        if (col + 1 < land[0].length && !vis[row][col + 1])
            dfs(ar, land, row, col + 1);
    }
}