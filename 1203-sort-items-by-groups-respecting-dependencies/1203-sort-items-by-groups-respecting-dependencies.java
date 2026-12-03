class Solution {
    int ind = 0;
    int[] ans;

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        int gpId = m;
        ans = new int[n];

        Map<Integer, ArrayList<Integer>> component = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int grp = group[i];

            if (grp == -1) {
                grp = gpId;
                group[i] = gpId++;
            }

            component.computeIfAbsent(grp, k -> new ArrayList<>()).add(i);
        }

        Map<Integer, List<Integer>> groupGraph = new HashMap<>();
        int[] grpInDegree = new int[gpId];

        Map<Integer, List<Integer>> graph = new HashMap<>();
        int[] localInDegree = new int[n];

        for (int to = 0; to < n; to++) {
            for (int from : beforeItems.get(to)) {

                graph.computeIfAbsent(from, k -> new ArrayList<>()).add(to);

                if (group[from] == group[to]) {
                    localInDegree[to]++;
                } else {
                    grpInDegree[group[to]]++;
                    groupGraph.computeIfAbsent(group[from], k -> new ArrayList<>()).add(group[to]);
                }
            }
        }
        int[] grpOrder = new int[gpId];
        int index = 0;

        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < gpId; i++) {
            if (grpInDegree[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                int cur = q.poll();

                grpOrder[index++] = cur;

                for (int j : groupGraph.getOrDefault(cur, Collections.emptyList())) {
                    grpInDegree[j]--;

                    if (grpInDegree[j] == 0) {
                        q.offer(j);
                    }
                }
            }
        }

        if (index != gpId) {
            return new int[] {};
        }

        for (int i = 0; i < gpId; i++) {
            if (!topoSort(component.get(grpOrder[i]), graph, localInDegree, group)) {
                return new int[] {};
            }
        }
        return ans;
    }

    public boolean topoSort(List<Integer> list, Map<Integer, List<Integer>> graph, int[] localInDegree, int[] group) {

        if (list == null)
            return true;

        int n = list.size();

        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int element = list.get(i);

            if (localInDegree[element] == 0) {
                q.offer(element);
            }
        }
        int counter = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                int cur = q.poll();

                ans[ind++] = cur;
                counter++;

                for (int j : graph.getOrDefault(cur, Collections.emptyList())) {

                    if (group[j] != group[cur])
                        continue;

                    localInDegree[j]--;

                    if (localInDegree[j] == 0) {
                        q.offer(j);
                    }
                }
            }
        }
        return counter == n;
    }
}