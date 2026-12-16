class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        int n = s.length();

        int[] first = new int[26];
        Arrays.fill(first,-1);

        int[] last = new int[26];
        Arrays.fill(last,-1);

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            if (first[ch] == -1) {
                first[ch] = i;
            }

            last[ch] = i;
        }

        int[][] pre = new int[26][26];

        for (int i = 0; i < 26; i++) {
            for (int j = i; j < 26; j++) {

                int start = 0;
                int end = n - 2;

                while (start < end) {
                    int mid = start + (end - start) / 2;
                    int left = 0;
                    int right = 0;

                    for (int c = i; c <= j; c++) {
                        if (first[c] != -1 && first[c] <= mid) {
                            left++;
                        }

                        if (last[c] > mid) {
                            right++;
                        }
                    }

                    if (left >= right) {
                        end = mid;
                    } else {
                        start = mid + 1;
                    }
                }

                int left = 0;
                int right = 0;

                for (int c = i; c <= j; c++) {
                    if (first[c] != -1 && first[c] <= start) {
                        left++;
                    }

                    if (last[c] > start) {
                        right++;
                    }
                }

                pre[i][j] = left == right ? start: -1;

            }
        }

        int [] ans = new int [queries.length];

        for(int m = 0; m < queries.length; m++){
            String q = queries[m];

            int c = q.charAt(0) - 'a';
            int d = q.charAt(1) - 'a';

            ans[m] = pre[c][d];

        }
        return ans;
    }
}