class Solution {

    int[] parent;
    int[] size;

    public int find(int node) {
        if (parent[node] == node) {
            return node;
        }

        return parent[node] = find(parent[node]);
    }

    public void unionBySize(int u, int v) {
        int rootU = find(u);
        int rootV = find(v);

        if (rootU == rootV) {
            return;
        }

        if (size[rootU] > size[rootV]) {
            int temp = rootU;
            rootU = rootV;
            rootV = temp;
        }

        parent[rootU] = rootV;
        size[rootV] += size[rootU];
    }

    public String smallestStringWithSwaps(
            String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Step 1: Build the connected components.
        for (List<Integer> pair : pairs) {
            unionBySize(pair.get(0), pair.get(1));
        }

        // Step 2: Count characters in each component.
        int[][] freq = new int[n][26];

        for (int i = 0; i < n; i++) {
            int root = find(i);
            freq[root][s.charAt(i) - 'a']++;
        }

        // Step 3: Reconstruct the smallest string.
        StringBuilder result = new StringBuilder(n);

        int[] nextChar = new int[n];

        for (int i = 0; i < n; i++) {
            int root = find(i);

            // Find the smallest remaining character.
            while (nextChar[root] < 26 &&
                   freq[root][nextChar[root]] == 0) {
                nextChar[root]++;
            }

            int ch = nextChar[root];

            result.append((char) ('a' + ch));

            freq[root][ch]--;
        }

        return result.toString();
    }
}