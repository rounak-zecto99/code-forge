class Solution {
    int[] dr = { -1, -1, -1, 0, 0, 1, 1, 1 };
    int[] dc = { -1, 0, 1, -1, 1, -1, 0, 1 };

    public void gameOfLife(int[][] board) {

        int m = board.length;
        int n = board[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int live = lives(i, j, board);

                if (board[i][j] == 1 && live >= 2 && live <= 3) {
                    board[i][j] = 3;
                }

                if (board[i][j] == 0 && live == 3) {
                    board[i][j] = 2;
                }
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] >>= 1;
            }
        }

    }

    public int lives(int row, int col, int[][] board) {
        int m = board.length;
        int n = board[0].length;

        int lives = 0;

        for (int i = 0; i < 8; i++) {
            int nRow = row + dr[i];
            int nCol = col + dc[i];

            if (nRow < 0 || nRow + 1 > m || nCol < 0 || nCol + 1 > n) {
                continue;
            }

            lives += board[nRow][nCol] & 1;

        }
        return lives;
    }
}