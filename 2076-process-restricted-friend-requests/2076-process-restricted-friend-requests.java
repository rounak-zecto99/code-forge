import java.util.*;

class Solution {

    int[] parent;
    Set<Integer>[] forbidden;

    @SuppressWarnings("unchecked")
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        forbidden = new HashSet[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            forbidden[i] = new HashSet<>();
        }

        // Preprocess restrictions
        for (int[] res : restrictions) {
            int u = res[0];
            int v = res[1];

            forbidden[u].add(v);
            forbidden[v].add(u);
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

            // O(1) average restriction check
            if (forbidden[rootU].contains(rootV)) {
                continue;
            }

            merge(rootU, rootV);
            ans[i] = true;
        }

        return ans;
    }

    public int findParent(int node) {
        if (parent[node] == node)
            return node;

        return parent[node] = findParent(parent[node]);
    }

    public void merge(int a, int b) {

        // Always merge the smaller forbidden set into the larger one
        if (forbidden[a].size() < forbidden[b].size()) {
            int temp = a;
            a = b;
            b = temp;
        }

        parent[b] = a;

        // Update all restrictions pointing to the old component b
        for (int neighbor : forbidden[b]) {

            forbidden[neighbor].remove(b);
            forbidden[neighbor].add(a);

            forbidden[a].add(neighbor);
        }

        forbidden[a].remove(a);
        forbidden[a].remove(b);

        forbidden[b].clear();
    }
}