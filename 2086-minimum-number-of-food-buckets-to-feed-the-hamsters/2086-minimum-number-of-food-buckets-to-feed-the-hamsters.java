class Solution {
    public int minimumBuckets(String hamsters) {
        char[] ar = hamsters.toCharArray();
        int n = ar.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (ar[i] == '.' || ar[i] == 'B') {
                continue;
            }

            if (i > 0 && ar[i - 1] == 'B') {
                continue;
            }

            if (i < n - 1 && ar[i + 1] == '.') {
                ar[i + 1] = 'B';
                ans++;
            } else if (i > 0 && ar[i - 1] == '.') {
                ar[i - 1] = 'B';
                ans++;
            } else {
                return -1;
            }
        }
        return ans;
    }
}