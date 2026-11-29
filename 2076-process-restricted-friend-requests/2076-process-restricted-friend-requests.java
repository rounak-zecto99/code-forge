class Solution {
    int[] rank;
    int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        rank = new int[n];
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = findParent(u);
            int rootV = findParent(v);

            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] res : restrictions) {
                int a = res[0];
                int b = res[1];

                int rootA = findParent(a);
                int rootB = findParent(b);

                if ((rootA == rootU && rootB == rootV) ||
                        (rootA == rootV && rootB == rootU)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                UnionByRank(u, v);
                ans[i] = true;
            }
        }
        return ans;
    }

    public int findParent(int node) {
        if (node == parent[node])
            return node;

        return parent[node] = findParent(parent[node]);
    }

    public void UnionByRank(int u, int v) {
        int finalParent_u = findParent(u);
        int finalParent_v = findParent(v);

        if (finalParent_u == finalParent_v)
            return;

        if (rank[finalParent_v] < rank[finalParent_u]) {
            parent[finalParent_v] = finalParent_u;
        } else if (rank[finalParent_v] > rank[finalParent_u]) {
            parent[finalParent_u] = finalParent_v;
        } else {
            parent[finalParent_v] = finalParent_u;
            rank[finalParent_u]++;
        }
    }
}