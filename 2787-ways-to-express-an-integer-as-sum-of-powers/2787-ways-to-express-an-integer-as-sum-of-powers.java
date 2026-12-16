class Solution {
    int mod = 1000_000_007;
    int [][] dp;

    public int numberOfWays(int n, int x) {
        
        int []hash = new int[n+1];

        dp = new int [n+1][n+1];

        for(int []ar : dp){
            Arrays.fill(ar,-1);
        }

        for(int i = 1; i <= n; i++){
            int val =(int) Math.pow(i,x);

            if(val > n){
                break;
            }
            hash[val]++;
        }

        // System.out.println(Arrays.toString(hash));

        return helper(hash , n , n);
    }

    public int helper(int []hash , int target, int index){
        if(target == 0){
            return 1;
        }

        if(index == 0){
            return 0;
        }

        if(dp[index][target] != -1)
        return dp[index][target];

        int ways = 0;

        ways += helper(hash , target , index - 1);

        if(hash[index] != 0 && target >= index){
            ways += helper(hash , target - index , index - 1);
        }
        return dp[index][target] = ways % mod;
    }
}