class Solution {
    int []dp;
    //dp[i] = max indices we can visit starting at i
    public int maxJumps(int[] arr, int d) {
        
        int n = arr.length;

        dp = new int[n];

        int ans = 1;

        for(int i = 0 ; i < n; i++){
            ans = Math.max(ans , dfs(arr, i , d));
        }

        return ans;
    }

    public int dfs(int []arr, int idx, int d){
        if(dp[idx] != 0)
        return dp[idx];

        dp[idx] = 1;

        //left
        for(int j = idx - 1; j >= Math.max(0 , idx - d); j--){
            if(arr[j] >= arr[idx])
            break;

            dp[idx] = Math.max(dp[idx] , 1 + dfs(arr, j , d));
        }
        //we also try to go right and pick the best
        for(int j = idx + 1; j <= Math.min(arr.length - 1 , idx + d); j++){
            if(arr[j] >= arr[idx])
            break;

            dp[idx] = Math.max(dp[idx] , 1 + dfs(arr, j , d));
        }

        return dp[idx];
    }
}