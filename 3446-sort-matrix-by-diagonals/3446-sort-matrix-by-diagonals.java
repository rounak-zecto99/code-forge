class Solution {
    int n;
    int[][] grid;

    public int[][] sortMatrix(int[][] grid) {
        this.n = grid.length;
        this.grid = grid;

        PriorityQueue<Integer> min = new PriorityQueue<>();
        PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = n - 2; i > 0; i--) {
            put(0, i, min);
            place(0, i, min);
        }

        for (int i = 0; i < n; i++) {
            put(i, 0, max);
            place(i, 0, max);
        }
        return grid;
    }

    void put(int i, int j, PriorityQueue<Integer> heap) {
        while (i < n && j < n) {
            heap.offer(grid[i++][j++]);
        }
    }

    void place(int i, int j, PriorityQueue<Integer> heap) {
        while (!heap.isEmpty()) {
            grid[i++][j++] = heap.poll();
        }
    }
}