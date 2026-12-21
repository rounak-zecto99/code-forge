class Solution {
    int mod = 1_000_000_007;
    int[] nse;
    int[] pse;
    int n;

    public int totalStrength(int[] strength) {
        n = strength.length;
        pse = new int[n];
        nse = new int[n];

        prevSmaller(strength);
        nextSmaller(strength);

        long[] pref = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pref[i + 1] = (pref[i] + strength[i]) % mod;
        }

        long[] preSum = new long[n + 2];
        for (int i = 0; i <= n; i++) {
            preSum[i + 1] = (preSum[i] + pref[i]) % mod;
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int l = pse[i] + 1;
            int r = nse[i] - 1;

            long leftCount = i - l + 1;
            long rightCount = r - i + 1;

            long rightSum = (preSum[r + 2] - preSum[i + 1] + mod) % mod;
            long leftSum = (preSum[i + 1] - preSum[l] + mod) % mod;

            long totalStren = (leftCount * rightSum - rightCount * leftSum) % mod;
            totalStren = (totalStren + mod) % mod;

            ans = (ans + strength[i] * totalStren) % mod;
        }

        return (int) ans;
    }

    public void prevSmaller(int[] ar) {
        int[] stack = new int[n];
        int top = -1;
        for (int i = 0; i < n; i++) {
            while (top != -1 && ar[stack[top]] > ar[i]) top--;
            pse[i] = top == -1 ? -1 : stack[top];
            stack[++top] = i;
        }
    }

    public void nextSmaller(int[] ar) {
        int[] stack = new int[n];
        int top = -1;
        for (int i = n - 1; i >= 0; i--) {
            while (top != -1 && ar[stack[top]] >= ar[i]) top--;
            nse[i] = top == -1 ? n : stack[top];
            stack[++top] = i;
        }
    }
}