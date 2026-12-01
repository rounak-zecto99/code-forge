class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;

        if (n < 3) {
            return -1;
        }

        int M = 0;

        for (int num : nums) {
            M = Math.max(M, num);
        }

        int V = M + n;

        long INF = Long.MAX_VALUE / 4;

        long[][] pref = new long[n][V + 1];
        long[][] suf = new long[n][V + 1];

        // Base case: prefix starts at index 0
        for (int v = 1; v <= V; v++) {
            pref[0][v] = Math.abs((long) nums[0] - v);
        }

        // Calculate prefix DP
        for (int i = 1; i < n; i++) {
            long best = INF;

            for (int v = 1; v <= V; v++) {

                // Previous value must be smaller than v
                pref[i][v] = best + Math.abs((long) nums[i] - v);

                // Include v as a possible previous value
                best = Math.min(best, pref[i - 1][v]);
            }
        }

        // Base case: suffix ends at index n - 1
        for (int v = 1; v <= V; v++) {
            suf[n - 1][v] =
                Math.abs((long) nums[n - 1] - v);
        }

        // Calculate suffix DP
        for (int i = n - 2; i >= 0; i--) {
            long best = INF;

            for (int v = 1; v <= V; v++) {

                // Next value must be smaller than v
                suf[i][v] = best + Math.abs((long) nums[i] - v);

                // Include v as a possible next value
                best = Math.min(best, suf[i + 1][v]);
            }
        }

        long ans = INF;

        // Try every possible peak
        for (int peak = 1; peak < n - 1; peak++) {
            for (int v = 1; v <= V; v++) {

                long cost = pref[peak][v]
                         + suf[peak][v]
                         - Math.abs((long) nums[peak] - v);

                ans = Math.min(ans, cost);
            }
        }

        return ans >= INF ? -1 : (int) ans;
    }
}