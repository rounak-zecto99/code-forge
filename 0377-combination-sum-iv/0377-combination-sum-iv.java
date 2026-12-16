class Solution {
    int[] dp;

    public int combinationSum4(int[] nums, int target) {
        dp = new int[target + 1];
        Arrays.fill(dp, -1);

        return helper(nums, target);
    }

    public int helper(int[] nums, int target) {

        if (target == 0) {
            return 1;
        }

        if (dp[target] != -1) {
            return dp[target];
        }

        int ways = 0;

        for(int num : nums){
            if(target >= num){
                ways += helper(nums , target - num);
            }
        }

        return dp[target] = ways;
    }
}