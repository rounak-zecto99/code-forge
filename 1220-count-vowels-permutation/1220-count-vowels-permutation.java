class Solution {
    int MOD = 1000_000_007;

    public int countVowelPermutation(int n) {
        long[][] dp = new long[n][21];
        char[] arr = { 'a', 'e', 'i', 'o', 'u' };

        for (char ch : arr) {
            int cur = ch - 'a';

            dp[0][cur] = 1;
        }

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < 5; j++) {
                char cur = arr[j];

                if(cur == 'a'){
                    dp[i][cur - 'a']  = (dp[i-1]['e' - 'a'] + dp[i-1]['u' - 'a'] + dp[i-1]['i' - 'a']) % MOD;
                }
                else if(cur == 'e'){
                    dp[i][cur - 'a']  = (dp[i-1]['a' - 'a'] + dp[i-1]['i' - 'a']) % MOD;
                }
                else if(cur == 'i'){
                    dp[i][cur - 'a']  = (dp[i-1]['o' - 'a'] + dp[i-1]['e' - 'a']) % MOD;
                }
                else if(cur == 'o'){
                    dp[i][cur - 'a']  = (dp[i-1]['i' - 'a']) %MOD;
                }
                else{
                    dp[i][cur - 'a']  = (dp[i-1]['o' - 'a'] + dp[i-1]['i' - 'a']) %MOD;
                }
            }
        }

       System.out.println(Arrays.deepToString(dp));

       long ans = 0;

       for(int i = 0; i < 5; i++){
        int cur = arr[i] - 'a';
        ans = (ans + dp[n-1][cur]) %MOD;
       }
        return (int)ans;
    }
}