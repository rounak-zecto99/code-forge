class SummaryRanges {

    List<int[]> intervals;

    public SummaryRanges() {
        intervals = new ArrayList<>();
    }

    public void addNum(int value) {

        int left = 0;
        int right = intervals.size();

        // Find the first interval whose end >= value
        while (left < right) {
            int mid = left + (right - left) / 2;

            if (intervals.get(mid)[1] < value) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        int i = left;

        if (i < intervals.size() && intervals.get(i)[0] <= value) {
            return;
        }

        boolean mergeLeft = i > 0 && intervals.get(i - 1)[1] + 1 == value;

        boolean mergeRight = i < intervals.size() && intervals.get(i)[0] - 1 == value;

        if (mergeLeft && mergeRight) {
            intervals.get(i - 1)[1] = intervals.get(i)[1];
            intervals.remove(i);
        }

        // Merge with previous interval
        else if (mergeLeft) {
            intervals.get(i - 1)[1] = value;
        }

        // Merge with next interval
        else if (mergeRight) {
            intervals.get(i)[0] = value;
        }

        // Create a new interval
        else {
            intervals.add(i, new int[] { value, value });
        }
    }

    public int[][] getIntervals() {
        int[][] ans = new int[intervals.size()][2];

        for (int i = 0; i < intervals.size(); i++) {
            ans[i][0] = intervals.get(i)[0];
            ans[i][1] = intervals.get(i)[1];
        }

        return ans;
    }
}