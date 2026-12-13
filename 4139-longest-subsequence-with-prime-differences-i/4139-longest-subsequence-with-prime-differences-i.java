class Solution {
    boolean [] prime;
    int [][] dp;
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        prime = new boolean[101];
        dp = new int[n][n+1];

        for(int[] ar : dp){
            Arrays.fill(ar,-1);
        }

        for(int i = 2; i < 101; i++){
            if(!prime[i]){
                for(int j = i*i; j < 101; j+=i){
                    prime[j] = true;
                }
            }
        }
        prime[1] = true;

        return helper(nums,0,-1);
    }

    int helper(int[] nums, int index, int prev){
        if(index == nums.length){
            return 0;
        }

        if(dp[index][prev+1] != -1){
            return dp[index][prev+1];
        }

        int noTake = 0 + helper(nums, index + 1, prev);
        int Take = -1;

        if(prev == -1 || !prime[index - prev]){
            Take = 1 + helper(nums , index + 1, index);
        }
        return dp[index][prev+1] = Math.max(noTake, Take);
    }
}