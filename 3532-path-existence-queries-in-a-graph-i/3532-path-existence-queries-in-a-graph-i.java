class Solution {
    int[] parent;
    int[] size;

    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (int i = 0; i < n - 1; i++) {
            if (nums[i + 1] - nums[i] <= maxDiff) {
                UnionBySize(i, i + 1);
            }
        }
        
        boolean[] ans = new boolean[queries.length];
        int idx = 0;

        for (int[] query : queries) {
            int A = query[0];
            int B = query[1];

            int rootA = find(A);
            int rootB = find(B);

            ans[idx++] = rootA == rootB;
        }
        return ans;
    }

    public int upperBond(int s, int maxDiff, int cur, int[] nums) { //max <=
        int start = s;
        int end = nums.length;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] - cur <= maxDiff) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        return start;
    }

    public int find(int u) {
        if (u == parent[u])
            return u;

        return parent[u] = find(parent[u]);
    }

    public void UnionBySize(int u, int v) {
        int rootU = find(u);
        int rootV = find(v);

        if (rootU == rootV) {
            return;
        }

        if (size[rootU] < size[rootV]) {
            int temp = rootU;
            rootU = rootV;
            rootV = temp;
        }

        parent[rootV] = rootU;
        size[rootU] += size[rootV];
    }
}