class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] suffix = new long[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }

        int bestIndex = 0;
        long min = Integer.MAX_VALUE;

        long preSum = 0;

        for (int i = 0; i < n; i++) {
            preSum += nums[i];

            long avgPresum = preSum / (i + 1);

            long sufSum = 0;

            if (i + 1 < n) {
                sufSum = suffix[i + 1] / (n - i - 1);
            }

            if (Math.abs(sufSum - avgPresum) < min) {
                min = Math.abs(sufSum - avgPresum);
                bestIndex = i;
            }
        }
        return bestIndex;
    }
}