class Solution {
    List<List<Integer>> list;
    int[][] dp;
    int[] freq;

    public int minimumTotalPrice(int n, int[][] edges, int[] price, int[][] trips) {
        list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];

            list.get(a).add(b);
            list.get(b).add(a);
        }

        freq = new int[n];
        dp = new int[n][2];

        for (int[] trip : trips) {
            int start = trip[0];
            int end = trip[1];

            dfs(start, -1, end, freq);
        }
        // System.out.println(Arrays.toString(freq));
        solve(0, -1, price);

        return Math.min(dp[0][0], dp[0][1]);
    }

    boolean dfs(int node, int parent, int dest, int[] freq) {

        if (node == dest) {
            freq[node]++;
            return true;
        }

        freq[node]++;

        for (int next : list.get(node)) {

            if (next == parent)
                continue;

            if (dfs(next, node, dest, freq)) {
                return true;
            }
        }

        freq[node]--;
        return false;
    }

    void solve(int node, int parent, int[] price) {

        // Don't halve this node
        dp[node][0] = freq[node] * price[node];

        // Halve this node
        dp[node][1] = freq[node] * (price[node] / 2);

        for (int child : list.get(node)) {

            if (child == parent)
                continue;

            solve(child, node, price);

            // Current node is not halved:
            dp[node][0] += Math.min(
                    dp[child][0],
                    dp[child][1]);

            // Current node is halved:
            // Child MUST NOT be halved.
            dp[node][1] += dp[child][0];
        }
    }
}