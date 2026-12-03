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

        // Binary Search + DSU
        for (int i = 0; i < n; i++) {

            int upperB = upperBond(i, maxDiff, nums[i], nums);

            if (upperB > i + 1) {
                UnionBySize(i, upperB - 1);
            }
        }

        boolean[] ans = new boolean[queries.length];

        for (int i = 0; i < queries.length; i++) {

            int a = queries[i][0];
            int b = queries[i][1];

            ans[i] = find(a) == find(b);
        }

        return ans;
    }

    // First index where nums[index] - cur > maxDiff
    public int upperBond(int s, int maxDiff, int cur, int[] nums) {

        int start = s + 1;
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
        if (u == parent[u]) return u;

        return parent[u] = find(parent[u]);
    }

    public void UnionBySize(int u, int v) {

        int rootU = find(u);
        int rootV = find(v);

        if (rootU == rootV) return;

        if (size[rootU] < size[rootV]) {
            int temp = rootU;
            rootU = rootV;
            rootV = temp;
        }

        parent[rootV] = rootU;
        size[rootU] += size[rootV];
    }
}