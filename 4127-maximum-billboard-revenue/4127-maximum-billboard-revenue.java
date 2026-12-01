class Solution {
    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {

        int n = positions.length;

        long[] prefix = new long[n + 1];
        long[] suffix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            int prev = upperBond(positions, positions[i] - gap, i); //first city not compatiable,so pref[prev] can store the best so far like if it return 2 and then pref 2 stores best from 0 & 1.
            prefix[i + 1] = Math.max(prefix[i], revenue[i] + prefix[prev]);
        }

        for (int i = n - 1; i >= 0; i--) {
            int next = lowerBond(positions, positions[i] + gap, i);
            suffix[i] = Math.max(suffix[i + 1], revenue[i] + suffix[next]);
        }

        long ans = suffix[0];

        for (int i = 0; i < n; i++) {

            int prev = upperBond(positions, positions[i] - 2 * gap, i);
            int next = lowerBond(positions, positions[i] + 2 * gap, i);

            ans = Math.max(ans,
                    (long) boost * revenue[i] +
                            prefix[prev] +
                            suffix[next]);
        }
        return ans;
    }

    public int lowerBond(int[] positions, int target, int s) {

        int start = s;
        int end = positions.length;

        while (start < end) {
            int mid = start + ((end - start) >> 1);

            if (positions[mid] < target) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        return end;
    }

    public int upperBond(int[] positions, int target, int e) {

        int start = 0;
        int end = e;

        while (start < end) {
            int mid = start + ((end - start) >> 1);

            if (positions[mid] <= target) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        return end;
    }
}