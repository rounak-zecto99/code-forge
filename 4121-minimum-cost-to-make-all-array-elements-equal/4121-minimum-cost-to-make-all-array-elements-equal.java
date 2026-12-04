
class Solution {
    public long minCost(int[] nums) {
        int n = nums.length;
        long ans = Long.MAX_VALUE;

        int i = 0;

        while (i < n) {
            int start = i;
            int cur = nums[i];

            while (i < n && nums[i] == cur) {
                i++;
            }

            int end = i - 1;

            if (end > 0 && start < n - 1) { //Group contains an index greater than 0 && Group contains an index lower than n-1
                long cost = (long) (start + n - 1 - end) * cur;
                ans = Math.min(ans, cost);
            }
        }

        return ans;
    }
}
