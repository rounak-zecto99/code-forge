class SummaryRanges {
    TreeMap<Integer, Integer> map;

    public SummaryRanges() {
        map = new TreeMap<>();
    }

    public void addNum(int value) {

        Map.Entry<Integer, Integer> lower = map.floorEntry(value);
        Map.Entry<Integer, Integer> upper = map.ceilingEntry(value);

        // Case 1: Value is already inside an interval
        if (lower != null && lower.getValue() >= value) {
            return;
        }

        // Case 2: Merge with both intervals
        if (lower != null && upper != null &&
                lower.getValue() + 1 == value &&
                upper.getKey() == value + 1) {

            int start = lower.getKey();
            int end = upper.getValue();

            map.remove(lower.getKey());
            map.remove(upper.getKey());

            map.put(start, end);
        }

        // Case 3: Merge with the previous interval
        else if (lower != null && lower.getValue() + 1 == value) {
            map.put(lower.getKey(), value);
        }

        // Case 4: Merge with the next interval
        else if (upper != null && upper.getKey() - 1 == value) {
            map.remove(upper.getKey());
            map.put(value, upper.getValue());
        }

        // Case 5: Create a new interval
        else {
            map.put(value, value);
        }

    }

    public int[][] getIntervals() {
        int[][] ans = new int[map.size()][2];
        int i = 0;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            ans[i][0] = entry.getKey();
            ans[i][1] = entry.getValue();
            i++;
        }

        return ans;
    }
}

/**
 * Your SummaryRanges object will be instantiated and called as such:
 * SummaryRanges obj = new SummaryRanges();
 * obj.addNum(value);
 * int[][] param_2 = obj.getIntervals();
 */