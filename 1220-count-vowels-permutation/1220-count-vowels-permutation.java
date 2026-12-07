class Solution {
    int MOD = 1000_000_007;

    public int countVowelPermutation(int n) {

        int[] prev = new int[21];
        int[] next = new int[21];

        char[] arr = { 'a', 'e', 'i', 'o', 'u' };

        for (char ch : arr) {
            int cur = ch - 'a';

            prev[cur] = 1;
        }

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < 5; j++) {
                char cur = arr[j];

                if(cur == 'a'){
                    next[cur - 'a']  = ((prev['e' - 'a'] + prev['u' - 'a'])%MOD + prev['i' - 'a']) % MOD;
                }
                else if(cur == 'e'){
                    next[cur - 'a']  = (prev['a' - 'a'] + prev['i' - 'a']) % MOD;
                }
                else if(cur == 'i'){
                    next[cur - 'a']  = (prev['o' - 'a'] + prev['e' - 'a']) % MOD;
                }
                else if(cur == 'o'){
                    next[cur - 'a']  = prev['i' - 'a'] % MOD;
                }
                else{
                    next[cur - 'a']  = (prev['o' - 'a'] + prev['i' - 'a']) %MOD;
                }
            }
            int []temp = prev;
            prev = next;
            next = temp;
        }

    //    System.out.println(Arrays.deepToString(dp));

       int ans = 0;

       for(int i = 0; i < 5; i++){
        int cur = arr[i] - 'a';
        ans = (ans + prev[cur]) %MOD;
       }
        return ans;
    }
}