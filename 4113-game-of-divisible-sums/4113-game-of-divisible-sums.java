class Solution {
    long []dp;
    public long maxDifference(int[] nums) {
        int n = nums.length;

        dp = new long[n];
        Arrays.fill(dp,-1l);

        return helper(nums, 0);
    }

    public long helper(int[] nums, int left) {
        if (left >= nums.length) {
            return 0;
        }

        if(dp[left] != -1){
            return dp[left];
        }

        // single element taking case

        int parity = nums[left] % 3;

        long one;

        if (parity == 0) {
            one = nums[left] - helper(nums, left + 1);
        } else {
            one = nums[left] + helper(nums, left + 1);
        }

        long two = Long.MIN_VALUE;

        if (left < nums.length - 1) { // At least 2 element are there

            long sum = nums[left] + nums[left+1];
            int p =(int) sum %3;

            if (p == 0) {
                two = sum - helper(nums, left + 2);
            } else {
                two = sum + helper(nums, left + 2);
            }
        }
        return dp[left] = Math.max(one,two);
    }
}